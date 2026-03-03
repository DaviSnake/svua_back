package cl.aracridav.svua.service;

import cl.aracridav.svua.request.ChangePasswordRequest;
import cl.aracridav.svua.request.RegisterRequest;
import cl.aracridav.svua.request.UpdateUsuarioRequest;
import cl.aracridav.svua.response.UsuarioResponse;

public interface UsuarioService {
    
    public UsuarioResponse registrarUsuario(RegisterRequest request, Long empresaId);

    public UsuarioResponse actualizarUsuario(Long empresaId, Long usuarioId, UpdateUsuarioRequest request);
    
    public void eliminarUsuario(Long empresaId, Long usuarioId);

    public void cambiarPassword(Long empresaId, Long usuarioId, ChangePasswordRequest request);

}
