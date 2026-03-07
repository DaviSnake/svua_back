package cl.aracridav.svua.mantenimiento.plan.dto.response;

import java.time.LocalDate;

import cl.aracridav.svua.mantenimiento.plan.entity.TipoMantenimiento;
import lombok.Data;

@Data
public class PlanMantenimientoReponse {

    private Long id;
    private TipoMantenimiento tipoMantenimiento;
    private Integer frecuenciaDias;
    private String descripcion;
    private Boolean estaActivo;
    private LocalDate ultimaEjecucion;
    private LocalDate proximaEjecucion;
    private Long activoId;

}
