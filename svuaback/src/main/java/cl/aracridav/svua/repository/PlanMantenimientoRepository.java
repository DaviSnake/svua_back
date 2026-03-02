package cl.aracridav.svua.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.aracridav.svua.model.PlanMantenimiento;

@Repository
public interface PlanMantenimientoRepository extends JpaRepository<PlanMantenimiento, Long> {
    
    // 🔹 Buscar todos los planes activos
    List<PlanMantenimiento> findByEstaActivoTrue();

    // 🔹 Buscar planes por ID del activo
    List<PlanMantenimiento> findByActivoId(Long activoId);

    // 🔹 Buscar planes activos por activo
    List<PlanMantenimiento> findByActivoIdAndEstaActivoTrue(Long activoId);

    // 🔹 Buscar planes activos cuya próxima ejecución sea hoy o anterior
    List<PlanMantenimiento> 
        findByEstaActivoTrueAndProximaEjecucionLessThanEqual(LocalDate fecha);
}
