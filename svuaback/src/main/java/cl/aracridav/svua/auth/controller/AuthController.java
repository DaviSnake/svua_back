package cl.aracridav.svua.auth.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.aracridav.svua.auth.dto.request.LoginRequest;
import cl.aracridav.svua.auth.dto.request.RefreshTokenRequest;
import cl.aracridav.svua.auth.dto.response.AuthResponse;
import cl.aracridav.svua.auth.entity.RefreshToken;
import cl.aracridav.svua.auth.repository.RefreshTokenRepository;
import cl.aracridav.svua.auth.service.RefreshTokenService;
import cl.aracridav.svua.config.security.JwtService;
import cl.aracridav.svua.config.security.UsuarioPrincipal;
import cl.aracridav.svua.empresa.entity.Empresa;
import cl.aracridav.svua.empresa.repository.EmpresaRepository;
import cl.aracridav.svua.shared.constants.AppConstants;
import cl.aracridav.svua.shared.exception.BusinessException;
import cl.aracridav.svua.shared.exception.InvalidRefreshTokenException;
import cl.aracridav.svua.usuario.entity.Usuario;
import cl.aracridav.svua.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/svua/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final UsuarioRepository usuarioRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmpresaRepository empresaRepository;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        Authentication auth;

        Usuario usuario = usuarioRepository
            .findByEmail(request.getEmail())
            .orElseThrow(() ->
                    new BusinessException("Credenciales inválidas"));

        // 🔓 Verificar desbloqueo automático
        verificarDesbloqueoAutomatico(usuario);
        
        // 🔒 1️⃣ Usuario activo
        if (!usuario.getActivo()) {
                throw new BusinessException("Usuario inactivo");
        }

        Empresa empresa = usuario.getEmpresa();

        // 🔒 2️⃣ Empresa activa
        if (!empresa.getActiva()) {
                throw new BusinessException(
                        "La empresa se encuentra Inactiva");
        }

        // 🔒 3️⃣ Validar vencimiento de plan
        if (empresa.getFechaFinPlan().isBefore(LocalDate.now())) {

                empresa.setActiva(false);
                empresaRepository.save(empresa);

                throw new BusinessException(
                        "El Plan de la Empresa ha vencido");
        }

        try{
                auth = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );

                // ✅ Login correcto → resetear intentos
                usuario.setIntentosFallidos(0);
                usuario.setFechaBloqueo(null);
                usuarioRepository.save(usuario);

        } catch (BadCredentialsException e) {
                manejarIntentoFallido(usuario);
                throw new BusinessException("Correo o contraseña incorrectos");
        }

        // 🔹 Generar principal
        UsuarioPrincipal userPrincipal =
            (UsuarioPrincipal) auth.getPrincipal();

        // 🔐 Validar contraseña
        if (!passwordEncoder.matches(
                request.getPassword(),
                usuario.getPassword())) {

                throw new BusinessException("Credenciales inválidas");
        }

        String accessToken = jwtService.generateToken(userPrincipal);

        RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(usuario);

        return AuthResponse.builder()
            .accessToken(accessToken)
            .refreshToken(refreshToken.getToken())
            .email(usuario.getEmail())
            .rol(usuario.getRol())
            .empresaId(usuario.getEmpresa().getId())
            .build();
    }

    @PostMapping("/refresh")
    public AuthResponse refreshToken(@RequestBody RefreshTokenRequest request) {

        RefreshToken oldToken = refreshTokenRepository
            .findByToken(request.getRefreshToken())
            .map(refreshTokenService::verifyExpiration)
            .orElseThrow(() ->
                    new InvalidRefreshTokenException("Refresh token inválido o expirado"));

        Usuario usuario = oldToken.getUsuario();

        // 🔥 Eliminar token viejo (ROTACIÓN)
        refreshTokenService.deleteToken(oldToken);

        // 🔥 Crear nuevo refresh token
        RefreshToken newRefreshToken =
                refreshTokenService.createRefreshToken(usuario);

        // 🔥 Crear nuevo access token
        UsuarioPrincipal principal =
                new UsuarioPrincipal(usuario);

        String newAccessToken =
                jwtService.generateToken(principal);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken.getToken())
                .email(usuario.getEmail())
                .rol(usuario.getRol())
                .empresaId(usuario.getEmpresa().getId())
                .build();
    }

    private void manejarIntentoFallido(Usuario usuario) {

        int nuevosIntentos = usuario.getIntentosFallidos() + 1;
        usuario.setIntentosFallidos(nuevosIntentos);

        if (nuevosIntentos >= AppConstants.MAX_INTENTOS) {
                usuario.setActivo(false);
                usuario.setFechaBloqueo(LocalDateTime.now());
        }

        usuarioRepository.save(usuario);
    }

    private void verificarDesbloqueoAutomatico(Usuario usuario) {

        if (Boolean.TRUE.equals(!usuario.getActivo())
                && usuario.getFechaBloqueo() != null) {

                LocalDateTime desbloqueo =
                        usuario.getFechaBloqueo().plusMinutes(AppConstants.MINUTOS_BLOQUEO);

                if (LocalDateTime.now().isAfter(desbloqueo)) {

                usuario.setActivo(true);
                usuario.setIntentosFallidos(0);
                usuario.setFechaBloqueo(null);

                usuarioRepository.save(usuario);
                }
        }
    }

}
