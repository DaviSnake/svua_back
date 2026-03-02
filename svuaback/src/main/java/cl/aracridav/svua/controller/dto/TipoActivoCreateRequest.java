package cl.aracridav.svua.controller.dto;

import lombok.Data;

@Data
public class TipoActivoCreateRequest {
    private String nombre;
    private String descripcion;
    private Integer vidaUtilReferencialMeses;
}
