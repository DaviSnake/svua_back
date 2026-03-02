package cl.aracridav.svua.controller.dto;

import lombok.Data;

@Data
public class UbicacionCreateRequest {

    private String nombre;
    private String descripcion;
    private String direccion;

}
