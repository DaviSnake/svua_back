package cl.aracridav.svua.service;

import java.util.List;

import cl.aracridav.svua.model.PlanMantenimiento;
import cl.aracridav.svua.request.PlanMantenimientoCreateRequest;

public interface PlanMantenimientoService {

    PlanMantenimiento crear(Long activoId, PlanMantenimientoCreateRequest request);

    PlanMantenimiento actualizar(Long id, PlanMantenimientoCreateRequest request);

    void desactivar(Long id);

    List<PlanMantenimiento> obtenerPlanesVencidos();

    void procesarPlanesVencidos(); // Para scheduler

}
