package cl.aracridav.svua.controller.dto;

import cl.aracridav.svua.model.enums.TipoMantenimiento;
import lombok.Data;

@Data
public class PlanMantenimientoCreateRequest {

    private TipoMantenimiento tipoMantenimiento;
    private Integer frecuenciaDias;
    private String descripcion;

}
