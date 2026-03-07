package cl.aracridav.svua.mantenimiento.repuesto.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.aracridav.svua.empresa.entity.Empresa;
import cl.aracridav.svua.mantenimiento.repuesto.entity.Repuesto;

@Repository
public interface RepuestoRepository extends JpaRepository<Repuesto, Long> {

    List<Repuesto> findByEmpresa(Empresa empresa);

    boolean existsByCodigoAndEmpresa(String codigo, Empresa empresa);

}
