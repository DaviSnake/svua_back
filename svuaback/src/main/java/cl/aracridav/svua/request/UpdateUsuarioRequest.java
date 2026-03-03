package cl.aracridav.svua.request;

import cl.aracridav.svua.model.enums.RolUsuario;
import lombok.Data;

@Data
public class UpdateUsuarioRequest {

    private String nombre;
    private RolUsuario rol;
    private Boolean activo;
}
