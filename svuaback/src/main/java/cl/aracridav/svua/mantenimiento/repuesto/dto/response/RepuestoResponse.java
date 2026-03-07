package cl.aracridav.svua.mantenimiento.repuesto.dto.response;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class RepuestoResponse {

    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal costoUnitario;
    private Integer stockMinimo;
    private Boolean activo;

}
