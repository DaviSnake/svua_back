package cl.aracridav.svua.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.aracridav.svua.controller.dto.EmpresaCreateRequest;
import cl.aracridav.svua.exception.BusinessException;
import cl.aracridav.svua.model.Empresa;
import cl.aracridav.svua.model.enums.TipoPlan;
import cl.aracridav.svua.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class EmpresaServiceImpl implements EmpresaService {

    private final EmpresaRepository empresaRepository;

    @Override
    public Empresa crearEmpresa(EmpresaCreateRequest request) {

        if (empresaRepository.existsByRut(request.getRut())) {
            throw new BusinessException("Ya existe una empresa con ese RUT");
        }

        if (empresaRepository.existsByNombre(request.getNombre())) {
            throw new BusinessException("Ya existe una empresa con ese nombre");
        }

        request.setActiva(true);
        request.setFechaCreacion(LocalDateTime.now());

        Empresa empresa = Empresa.builder()
                    .nombre(request.getNombre())
                    .rut(request.getRut())
                    .emailContacto(request.getEmailContacto())
                    .telefono(request.getTelefono())
                    .direccion(request.getDireccion())
                    .maxUsuarios(request.getMaxUsuarios())
                    .maxActivos(request.getMaxActivos())
                    .tipoPlan(TipoPlan.BASICO)
                    .activa(request.getActiva())
                    .fechaCreacion(request.getFechaCreacion())
                    .build();

        return empresaRepository.save(empresa);
    }

    @Override
    public Empresa actualizar(Long id, Empresa empresaActualizada) {

        Empresa empresa = empresaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Empresa no encontrada"));

        empresa.setNombre(empresaActualizada.getNombre());
        empresa.setTelefono(empresaActualizada.getTelefono());
        empresa.setDireccion(empresaActualizada.getDireccion());
        empresa.setEmailContacto(empresaActualizada.getEmailContacto());
        empresa.setTipoPlan(empresaActualizada.getTipoPlan());
        empresa.setMaxUsuarios(empresaActualizada.getMaxUsuarios());
        empresa.setMaxActivos(empresaActualizada.getMaxActivos());
        empresa.setFechaActualizacion(LocalDateTime.now());

        return empresaRepository.save(empresa);
    }

    @Override
    @Transactional(readOnly = true)
    public Empresa obtenerPorId(Long id) {
        return empresaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Empresa no encontrada"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Empresa> listar() {
        return empresaRepository.findAll();
    }

    @Override
    public void desactivar(Long id) {

        Empresa empresa = empresaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Empresa no encontrada"));

        empresa.setActiva(false);
        empresa.setFechaActualizacion(LocalDateTime.now());

        empresaRepository.save(empresa);
    }

}
