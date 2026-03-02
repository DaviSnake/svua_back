package cl.aracridav.svua.controller;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.aracridav.svua.exception.BusinessException;
import cl.aracridav.svua.exception.InvalidRefreshTokenException;
import cl.aracridav.svua.model.RefreshToken;
import cl.aracridav.svua.model.Usuario;
import cl.aracridav.svua.repository.RefreshTokenRepository;
import cl.aracridav.svua.repository.UsuarioRepository;
import cl.aracridav.svua.request.LoginRequest;
import cl.aracridav.svua.request.RefreshTokenRequest;
import cl.aracridav.svua.response.AuthResponse;
import cl.aracridav.svua.security.UsuarioPrincipal;
import cl.aracridav.svua.service.JwtService;
import cl.aracridav.svua.service.RefreshTokenService;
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

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        Authentication auth;

        try{
                auth = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );

        } catch (BadCredentialsException e) {
                throw new BusinessException("Correo o contraseña incorrectos");
        }

        UsuarioPrincipal userPrincipal =
            (UsuarioPrincipal) auth.getPrincipal();

         Usuario usuario = usuarioRepository
            .findByEmail(request.getEmail())
            .orElseThrow();

        String accessToken = jwtService.generateToken(userPrincipal);

        RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(usuario);

        //return Map.of("token", token);
        return AuthResponse.builder()
            .accessToken(accessToken)
            .refreshToken(refreshToken.getToken())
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
                .build();
    }

}
