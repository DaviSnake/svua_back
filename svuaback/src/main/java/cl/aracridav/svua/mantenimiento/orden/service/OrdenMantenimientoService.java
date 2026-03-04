package cl.aracridav.svua.mantenimiento.orden.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import cl.aracridav.svua.mantenimiento.orden.entity.OrdenMantenimiento;
import cl.aracridav.svua.mantenimiento.plan.entity.TipoMantenimiento;

public interface OrdenMantenimientoService {

    public OrdenMantenimiento crearOrden(
            Long activoId,
            Long usuarioId,
            TipoMantenimiento tipo,
            LocalDate fechaProgramada,
            String observaciones
    );

    public OrdenMantenimiento generarDesdePlan(Long planId, Long usuarioId);

    public OrdenMantenimiento cerrarOrden(
            Long ordenId,
            BigDecimal costo,
            String observacionesFinales
    );

    public OrdenMantenimiento cancelarOrden(Long ordenId, String motivo);

    public List<OrdenMantenimiento> obtenerOrdenesVencidas();

    public OrdenMantenimiento ejecutarOrden(Long idOrden);
}
