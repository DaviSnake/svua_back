package cl.aracridav.svua.mantenimiento.orden.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.aracridav.svua.inventario.activo.entity.Activo;
import cl.aracridav.svua.inventario.activo.repository.ActivoRepository;
import cl.aracridav.svua.mantenimiento.orden.entity.EstadoOrden;
import cl.aracridav.svua.mantenimiento.orden.entity.OrdenMantenimiento;
import cl.aracridav.svua.mantenimiento.orden.repository.OrdenMantenimientoRepository;
import cl.aracridav.svua.mantenimiento.plan.entity.PlanMantenimiento;
import cl.aracridav.svua.mantenimiento.plan.entity.TipoMantenimiento;
import cl.aracridav.svua.mantenimiento.plan.repository.PlanMantenimientoRepository;
import cl.aracridav.svua.shared.exception.BusinessException;
import cl.aracridav.svua.usuario.entity.Usuario;
import cl.aracridav.svua.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class OrdenMantenimientoServiceImpl implements OrdenMantenimientoService {

    private final OrdenMantenimientoRepository ordenRepository;
    private final ActivoRepository activoRepository;
    private final UsuarioRepository usuarioRepository;
    private final PlanMantenimientoRepository planRepository;

    public OrdenMantenimiento ejecutarOrden(Long idOrden) {

        OrdenMantenimiento orden = ordenRepository.findById(idOrden)
            .orElseThrow(() ->
                new BusinessException("Orden no existe")
            );

        Activo activo = orden.getActivo();

        if ("BAJA".equals(activo.getEstadoActual().toString())) {
            throw new BusinessException(
                "No se puede mantener un activo dado de baja"
            );
        }

        orden.setEstado(EstadoOrden.EN_EJECUCION);
        orden.setFechaEjecucion(LocalDate.now());

        return orden;
    }

    /*
     * =========================================
     * CREAR ORDEN MANUAL
     * =========================================
     */
    public OrdenMantenimiento crearOrden(
            Long activoId,
            Long usuarioId,
            TipoMantenimiento tipo,
            LocalDate fechaProgramada,
            String observaciones
    ) {

        Activo activo = activoRepository.findById(activoId)
                .orElseThrow(() -> new BusinessException("Activo no existe"));

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new BusinessException("Usuario no existe"));

        // 🔥 Regla: no permitir otra orden pendiente
        boolean existePendiente = ordenRepository
                .existsByActivoIdAndEstado(activoId, EstadoOrden.PENDIENTE);

        if (existePendiente) {
            throw new BusinessException("Ya existe una orden pendiente para este activo");
        }

        OrdenMantenimiento orden = new OrdenMantenimiento();
        orden.setActivo(activo);
        orden.setUsuario(usuario);
        orden.setTipoMantenimiento(tipo);
        orden.setFechaProgramada(fechaProgramada);
        orden.setEstado(EstadoOrden.PENDIENTE);
        orden.setObservaciones(observaciones);

        return ordenRepository.save(orden);
    }

    /*
     * =========================================
     * GENERAR ORDEN DESDE PLAN PREVENTIVO
     * =========================================
     */
    public OrdenMantenimiento generarDesdePlan(Long planId, Long usuarioId) {

        PlanMantenimiento plan = planRepository.findById(planId)
                .orElseThrow(() -> new BusinessException("Plan no existe"));

        if (!plan.getEstaActivo()) {
            throw new BusinessException("El plan no está activo");
        }

        Long activoId = plan.getActivo().getId();

        boolean existePendiente = ordenRepository
                .existsByActivoIdAndEstado(activoId, EstadoOrden.PENDIENTE);

        if (existePendiente) {
            throw new BusinessException("Ya existe orden pendiente para este activo");
        }

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new BusinessException("Usuario no existe"));

        OrdenMantenimiento orden = new OrdenMantenimiento();
        orden.setActivo(plan.getActivo());
        orden.setUsuario(usuario);
        orden.setTipoMantenimiento(plan.getTipoMantenimiento());
        orden.setFechaProgramada(plan.getProximaEjecucion());
        orden.setEstado(EstadoOrden.PENDIENTE);
        orden.setPlanMantenimiento(plan);

        return ordenRepository.save(orden);
    }

    /*
     * =========================================
     * CERRAR ORDEN
     * =========================================
     */
    public OrdenMantenimiento cerrarOrden(
            Long ordenId,
            BigDecimal costo,
            String observacionesFinales
    ) {

        OrdenMantenimiento orden = ordenRepository.findById(ordenId)
                .orElseThrow(() -> new BusinessException("Orden no existe"));

        if (orden.getEstado() != EstadoOrden.PENDIENTE) {
            throw new BusinessException("Solo se pueden cerrar órdenes pendientes");
        }

        orden.setEstado(EstadoOrden.COMPLETADA);
        orden.setFechaEjecucion(LocalDate.now());
        orden.setCosto(costo);
        orden.setObservaciones(observacionesFinales);

        return ordenRepository.save(orden);
    }

    /*
     * =========================================
     * CANCELAR ORDEN
     * =========================================
     */
    public OrdenMantenimiento cancelarOrden(Long ordenId, String motivo) {

        OrdenMantenimiento orden = ordenRepository.findById(ordenId)
                .orElseThrow(() -> new BusinessException("Orden no existe"));

        if (orden.getEstado() == EstadoOrden.COMPLETADA) {
            throw new BusinessException("No se puede cancelar una orden cerrada");
        }

        orden.setEstado(EstadoOrden.CANCELADA);
        orden.setObservaciones(motivo);

        return ordenRepository.save(orden);
    }

    /*
     * =========================================
     * LISTAR ÓRDENES VENCIDAS
     * =========================================
     */
    @Transactional(readOnly = true)
    public List<OrdenMantenimiento> obtenerOrdenesVencidas() {
        return ordenRepository.findOrdenesVencidas(LocalDate.now());
    }

}
