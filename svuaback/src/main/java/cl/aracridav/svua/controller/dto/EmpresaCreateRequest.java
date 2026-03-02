package cl.aracridav.svua.controller.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class EmpresaCreateRequest {

    private String codigoInterno;
    private String nombre;
    private String rut;
    private String emailContacto;
    private String telefono;
    private String direccion;
    private String tipoPlan;
    private Integer maxUsuarios;
    private Integer maxActivos;

    private LocalDateTime fechaCreacion;
    private Boolean activa;

}
