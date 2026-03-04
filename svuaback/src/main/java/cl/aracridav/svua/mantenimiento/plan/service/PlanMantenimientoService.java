package cl.aracridav.svua.mantenimiento.plan.service;

import java.util.List;

import cl.aracridav.svua.mantenimiento.plan.dto.PlanMantenimientoCreateRequest;
import cl.aracridav.svua.mantenimiento.plan.entity.PlanMantenimiento;

public interface PlanMantenimientoService {

    PlanMantenimiento crear(Long activoId, PlanMantenimientoCreateRequest request);

    PlanMantenimiento actualizar(Long id, PlanMantenimientoCreateRequest request);

    void desactivar(Long id);

    List<PlanMantenimiento> obtenerPlanesVencidos();

    void procesarPlanesVencidos(); // Para scheduler

}
