package cl.aracridav.svua.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import cl.aracridav.svua.controller.dto.PlanMantenimientoCreateRequest;
import cl.aracridav.svua.exception.BusinessException;
import cl.aracridav.svua.model.Activo;
import cl.aracridav.svua.model.OrdenMantenimiento;
import cl.aracridav.svua.model.PlanMantenimiento;
import cl.aracridav.svua.model.enums.EstadoOrden;
import cl.aracridav.svua.repository.ActivoRepository;
import cl.aracridav.svua.repository.OrdenMantenimientoRepository;
import cl.aracridav.svua.repository.PlanMantenimientoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
@Transactional
public class PlanMantenimientoServiceImpl implements PlanMantenimientoService {

    private final PlanMantenimientoRepository repository;
    private final ActivoRepository activoRepository;
    private final OrdenMantenimientoRepository ordenRepository;

    @Override
    public PlanMantenimiento crear(Long activoId, PlanMantenimientoCreateRequest request) {

        Activo activo = activoRepository.findById(activoId)
                .orElseThrow(() -> new BusinessException("Activo no encontrado"));

        PlanMantenimiento plan = new PlanMantenimiento();
        plan.setTipoMantenimiento(request.getTipoMantenimiento());
        plan.setFrecuenciaDias(request.getFrecuenciaDias());
        plan.setDescripcion(request.getDescripcion());
        plan.setEstaActivo(true);
        plan.setUltimaEjecucion(null);
        plan.setProximaEjecucion(LocalDate.now().plusDays(request.getFrecuenciaDias()));
        plan.setActivo(activo);

        return repository.save(plan);
    }

    @Override
    public PlanMantenimiento actualizar(Long id, PlanMantenimientoCreateRequest request) {

        PlanMantenimiento plan = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Plan no encontrado"));

        plan.setTipoMantenimiento(request.getTipoMantenimiento());
        plan.setFrecuenciaDias(request.getFrecuenciaDias());
        plan.setDescripcion(request.getDescripcion());

        return repository.save(plan);
    }

    @Override
    public void desactivar(Long id) {

        PlanMantenimiento plan = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Plan no encontrado"));

        plan.setEstaActivo(false);
        repository.save(plan);
    }

    @Override
    @Transactional
    public List<PlanMantenimiento> obtenerPlanesVencidos() {
        return repository.findByEstaActivoTrueAndProximaEjecucionLessThanEqual(LocalDate.now());
    }
    
    /**
     * Método que será usado por un Scheduler
     */
    @Override
    public void procesarPlanesVencidos() {

        List<PlanMantenimiento> planesVencidos = obtenerPlanesVencidos();

        for (PlanMantenimiento plan : planesVencidos) {

            // 🔎 Verificar que no exista orden pendiente
            boolean existeOrdenPendiente = ordenRepository
                    .existsByActivoIdAndEstado(
                            plan.getActivo().getId(),
                            EstadoOrden.PENDIENTE
                    );

            if (existeOrdenPendiente) {
                continue; // Evita duplicar órdenes
            }

            // 🛠 Crear orden preventiva automática
            OrdenMantenimiento orden = new OrdenMantenimiento();
            orden.setActivo(plan.getActivo());
            orden.setFechaProgramada(LocalDate.now());
            orden.setTipoMantenimiento(plan.getTipoMantenimiento());
            orden.setEstado(EstadoOrden.PENDIENTE);
            orden.setCosto(BigDecimal.ZERO);

            ordenRepository.save(orden);

            // 📅 Actualizar fechas del plan
            plan.setUltimaEjecucion(LocalDate.now());
            plan.setProximaEjecucion(LocalDate.now().plusDays(plan.getFrecuenciaDias()));

            repository.save(plan);
        }
    }

}
