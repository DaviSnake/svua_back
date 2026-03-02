package cl.aracridav.svua.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import cl.aracridav.svua.model.OrdenMantenimiento;
import cl.aracridav.svua.model.enums.TipoMantenimiento;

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
