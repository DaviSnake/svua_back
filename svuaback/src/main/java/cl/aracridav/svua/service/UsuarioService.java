package cl.aracridav.svua.service;

import cl.aracridav.svua.model.Usuario;
import cl.aracridav.svua.request.RegisterRequest;
import cl.aracridav.svua.response.UsuarioResponse;

public interface UsuarioService {

    Usuario crearUsuario(Usuario usuario);

    Usuario desactivarUsuario(Long idUsuario, Long ejecutorId);

    Usuario cambiarRol(Long idUsuario, String rolNuevo, Long ejecutorId);

    public UsuarioResponse registrarUsuario(RegisterRequest request);

}
