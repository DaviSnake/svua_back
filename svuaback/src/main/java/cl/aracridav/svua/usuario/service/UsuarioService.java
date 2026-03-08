package cl.aracridav.svua.usuario.service;

import java.util.List;

import cl.aracridav.svua.auth.dto.request.ChangePasswordRequest;
import cl.aracridav.svua.usuario.dto.request.RegisterRequest;
import cl.aracridav.svua.usuario.dto.request.UpdateUsuarioRequest;
import cl.aracridav.svua.usuario.dto.response.UsuarioResponse;

public interface UsuarioService {
    
    public UsuarioResponse registrarUsuario(RegisterRequest request, Long empresaId);

    public UsuarioResponse actualizarUsuario(Long empresaId, Long usuarioId, UpdateUsuarioRequest request);
    
    public void eliminarUsuario(Long empresaId, Long usuarioId);

    public void cambiarPassword(Long empresaId, Long usuarioId, ChangePasswordRequest request);

    public List<UsuarioResponse> listarUsuarios();

}
