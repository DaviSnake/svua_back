package cl.aracridav.svua.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import cl.aracridav.svua.exception.BusinessException;
import cl.aracridav.svua.mapper.UsuarioMapper;
import cl.aracridav.svua.model.Empresa;
import cl.aracridav.svua.model.Usuario;
import cl.aracridav.svua.model.enums.RolUsuario;
import cl.aracridav.svua.repository.EmpresaRepository;
import cl.aracridav.svua.repository.UsuarioRepository;
import cl.aracridav.svua.request.RegisterRequest;
import cl.aracridav.svua.response.UsuarioResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final EmpresaRepository empresaRepository;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioMapper usuarioMapper;

    @Override
    public Usuario crearUsuario(Usuario usuario) {

        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new BusinessException("El email ya está registrado");
        }
        usuario.setActivo(true);

        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario desactivarUsuario(Long idUsuario, Long ejecutorId) {

        if (idUsuario.equals(ejecutorId)) {
            throw new BusinessException(
                "Un usuario no puede desactivarse a sí mismo"
            );
        }

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() ->
                    new BusinessException("Usuario no encontrado")
                );

        usuario.setActivo(false);
        return usuario;
    }

    @Override
    public Usuario cambiarRol(
            Long idUsuario,
            String rolNuevo,
            Long ejecutorId) {

        Usuario ejecutor = usuarioRepository.findById(ejecutorId)
                .orElseThrow();

        if (!"ADMIN".equals(ejecutor.getRol().toString())) {
            throw new BusinessException(
                "Solo ADMIN puede cambiar roles"
            );
        }

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() ->
                    new BusinessException("Usuario no encontrado")
                );


        return usuario;
    }

    @Override
    public UsuarioResponse registrarUsuario(RegisterRequest request) {

        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("El email ya está registrado");
        }

        if (request.getRol() == RolUsuario.SUPER_ADMIN) {
            throw new BusinessException("No se permite crear usuarios SUPER ADMIN");
        }

        Empresa empresa = empresaRepository.findById(request.getEmpresaId())
                .orElseThrow(() ->
                    new BusinessException("Empresa no encontrado"));

        Usuario usuario = Usuario.builder()
                .nombre(request.getNombre())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .rol(request.getRol())
                .activo(true)
                .empresa(empresa)
                .build();

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        return usuarioMapper.toResponse(usuarioGuardado);
    }

}
