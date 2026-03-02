package cl.aracridav.svua.controller.dto;

import lombok.Data;

@Data
public class ProveedorCreateRequest {

    private String nombre;
    private String rut;
    private String contacto;
    private String telefono;
    private String email;

}
