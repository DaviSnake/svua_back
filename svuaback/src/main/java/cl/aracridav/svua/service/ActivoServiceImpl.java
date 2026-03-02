package cl.aracridav.svua.service;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import cl.aracridav.svua.controller.dto.ActivoCreateRequest;
import cl.aracridav.svua.exception.BusinessException;
import cl.aracridav.svua.model.Activo;
import cl.aracridav.svua.model.Empresa;
import cl.aracridav.svua.model.HistorialEstadoActivo;
import cl.aracridav.svua.model.Proveedor;
import cl.aracridav.svua.model.TipoActivo;
import cl.aracridav.svua.model.Ubicacion;
import cl.aracridav.svua.model.enums.EstadoActivo;
import cl.aracridav.svua.repository.ActivoRepository;
import cl.aracridav.svua.repository.EmpresaRepository;
import cl.aracridav.svua.repository.HistorialEstadoActivoRepository;
import cl.aracridav.svua.repository.ProveedorRepository;
import cl.aracridav.svua.repository.TipoActivoRepository;
import cl.aracridav.svua.repository.UbicacionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ActivoServiceImpl implements ActivoService {

    private final ActivoRepository activoRepository;
    private final HistorialEstadoActivoRepository historialRepository;
    private final TipoActivoRepository tipoActivoRepository;
    private final UbicacionRepository ubicacionRepository;
    private final ProveedorRepository proveedorRepository;
    private final EmpresaRepository empresaRepository;

    @Override
    public Activo crearActivo(ActivoCreateRequest activoCreateRequest) {

         if (activoRepository.existsByCodigoInterno(activoCreateRequest.getCodigoInterno())) {
            throw new BusinessException("El código interno ya existe");
        }

        TipoActivo tipoActivo = tipoActivoRepository.findById(activoCreateRequest.getTipoActivoId())
                .orElseThrow(() -> new BusinessException("Tipo de activo no existe"));

        Ubicacion ubicacion = ubicacionRepository.findById(activoCreateRequest.getUbicacionId())
                .orElseThrow(() -> new BusinessException("Ubicación no existe"));

        Proveedor proveedor = proveedorRepository.findById(activoCreateRequest.getProveedorId())
                .orElseThrow(() -> new BusinessException("Proveedor no existe"));

        Empresa empresa = empresaRepository.findById(activoCreateRequest.getEmpresaId())
            .orElseThrow(() -> new BusinessException("Empresa no encontrado")
            );

        if (activoRepository.existsByCodigoInterno(
                activoCreateRequest.getCodigoInterno()
        )) {
            throw new BusinessException("Código interno duplicado");
        }

        activoCreateRequest.setEstadoActual(EstadoActivo.OPERATIVO);
        activoCreateRequest.setFechaAdquisicion(LocalDate.now());

        Activo activo = Activo.builder()
                .codigoInterno(activoCreateRequest.getCodigoInterno())
                .nombre(activoCreateRequest.getNombre())
                .descripcion(activoCreateRequest.getDescripcion())
                .tipoActivo(tipoActivo)
                .marca(activoCreateRequest.getMarca())
                .modelo(activoCreateRequest.getModelo())
                .numeroSerie(activoCreateRequest.getNumeroSerie())
                .fechaAdquisicion(activoCreateRequest.getFechaAdquisicion())
                .valorAdquisicion(activoCreateRequest.getValorAdquisicion())
                .vidaUtilMeses(activoCreateRequest.getVidaUtilMeses())
                .estadoActual(EstadoActivo.OPERATIVO)
                .ubicacion(ubicacion)
                .proveedor(proveedor)
                .empresa(empresa)
                .build();

        return activoRepository.save(activo);
    }

    @Override
    public Activo darDeBaja(Long idActivo, String motivo) {

        Activo activo = activoRepository.findById(idActivo)
            .orElseThrow(() ->
                new BusinessException("Activo no existe")
            );

        activo.setEstadoActual(EstadoActivo.BAJA);
        activo.setFechaBaja(LocalDate.now());
        activo.setMotivoBaja(motivo);

        return activo;
    }

    @Override
    public void actualizarEstado(Long idActivo, EstadoActivo estado) {

        Activo activo = activoRepository.findById(idActivo)
            .orElseThrow(() ->
                new BusinessException("Activo no encontrado")
            );

        Empresa empresa = empresaRepository.findById(idActivo)
            .orElseThrow(() ->
                new BusinessException("Empresa no encontrado")
            );

        activo.setEstadoActual(estado);

        historialRepository.save(
            new HistorialEstadoActivo(
                null,
                estado,
                LocalDateTime.now(),
                "Cambio automático",
                activo,
                empresa
            )
        );
    }

}
