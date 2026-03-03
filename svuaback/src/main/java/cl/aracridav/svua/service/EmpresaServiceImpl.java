package cl.aracridav.svua.service;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.aracridav.svua.exception.BusinessException;
import cl.aracridav.svua.mapper.GeneralMapper;
import cl.aracridav.svua.model.Empresa;
import cl.aracridav.svua.repository.EmpresaRepository;
import cl.aracridav.svua.request.CreateEmpresaRequest;
import cl.aracridav.svua.request.UpdateEmpresaRequest;
import cl.aracridav.svua.request.UpdatePlanEmpresaRequest;
import cl.aracridav.svua.response.EmpresaResponse;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class EmpresaServiceImpl implements EmpresaService {

    private final EmpresaRepository empresaRepository;
    private final GeneralMapper generalMapper;

    @Override
    public EmpresaResponse registrarEmpresa(
        CreateEmpresaRequest request) {

        if (empresaRepository.existsByRut(request.getRut())) {
            throw new BusinessException("El RUT ya está registrado");
        }

        if (empresaRepository.existsByNombre(request.getNombre())) {
            throw new BusinessException("Ya existe una empresa con ese nombre");
        }

        Empresa empresa = new Empresa();

        empresa.setNombre(request.getNombre());
        empresa.setRut(request.getRut());
        empresa.setEmailContacto(request.getEmailContacto());
        empresa.setTelefono(request.getTelefono());
        empresa.setDireccion(request.getDireccion());

        // 🔹 Configuración SaaS
        empresa.setTipoPlan(request.getTipoPlan());
        empresa.setMaxUsuarios(request.getMaxUsuarios());
        empresa.setMaxActivos(request.getMaxActivos());

        empresa.setFechaInicioPlan(LocalDate.now());
        empresa.setFechaFinPlan(LocalDate.now().plusMonths(1)); // ejemplo mensual

        empresa.setActiva(true);

        // 🔹 Auditoría
        empresa.setFechaCreacion(LocalDateTime.now());

        empresaRepository.save(empresa);

        return generalMapper.mapEmpresaToResponse(empresa);
    }

    @Override
    public EmpresaResponse actualizarEmpresa(
        Long empresaId,
        UpdateEmpresaRequest request) {

        Empresa empresa = empresaRepository.findById(empresaId)
                .orElseThrow(() ->
                        new BusinessException("Empresa no encontrada"));

        // 🔐 Actualización parcial segura
        if (request.getNombre() != null) {
            empresa.setNombre(request.getNombre());
        }

        if (request.getRut() != null) {
            empresa.setRut(request.getRut());
        }

        if (request.getDireccion() != null) {
            empresa.setDireccion(request.getDireccion());
        }

        if (request.getTelefono() != null) {
            empresa.setTelefono(request.getTelefono());
        }

        if (request.getActiva() != null) {
            empresa.setActiva(request.getActiva());
        }

        empresaRepository.save(empresa);

        return EmpresaResponse.builder()
                .id(empresa.getId())
                .nombre(empresa.getNombre())
                .rut(empresa.getRut())
                .direccion(empresa.getDireccion())
                .telefono(empresa.getTelefono())
                .activa(empresa.getActiva())
                .build();
    }

    @Override
    public EmpresaResponse actualizarPlan(
        Long empresaId,
        UpdatePlanEmpresaRequest request) {

        Empresa empresa = empresaRepository.findById(empresaId)
                .orElseThrow(() ->
                        new BusinessException("Empresa no encontrada"));

        empresa.setTipoPlan(request.getTipoPlan());
        empresa.setFechaInicioPlan(request.getFechaInicioPlan());
        empresa.setFechaFinPlan(request.getFechaFinPlan());
        empresa.setMaxUsuarios(request.getMaxUsuarios());
        empresa.setMaxActivos(request.getMaxActivos());
        empresa.setActiva(request.getActiva());

        empresa.setFechaActualizacion(LocalDateTime.now());

        empresaRepository.save(empresa);

        return generalMapper.mapEmpresaToResponse(empresa);
    }

    @Override
    @Transactional
    public void eliminarEmpresa(Long empresaId) {

        Empresa empresa = empresaRepository.findById(empresaId)
                .orElseThrow(() -> new BusinessException("Empresa no encontrada"));

        empresa.setActiva(false);
        empresa.setFechaFinPlan(LocalDate.now());

        empresaRepository.save(empresa);
    }
}
