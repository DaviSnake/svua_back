package cl.aracridav.svua.inventario.activo.service;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import cl.aracridav.svua.empresa.entity.Empresa;
import cl.aracridav.svua.empresa.repository.EmpresaRepository;
import cl.aracridav.svua.inventario.activo.dto.ActivoCreateRequest;
import cl.aracridav.svua.inventario.activo.entity.Activo;
import cl.aracridav.svua.inventario.activo.repository.ActivoRepository;
import cl.aracridav.svua.inventario.historial.entity.HistorialEstadoActivo;
import cl.aracridav.svua.inventario.historial.repository.HistorialEstadoActivoRepository;
import cl.aracridav.svua.inventario.tipoactivo.entity.TipoActivo;
import cl.aracridav.svua.inventario.tipoactivo.repository.TipoActivoRepository;
import cl.aracridav.svua.inventario.ubicacion.entity.Ubicacion;
import cl.aracridav.svua.inventario.ubicacion.repository.UbicacionRepository;
import cl.aracridav.svua.proveedor.entity.Proveedor;
import cl.aracridav.svua.proveedor.repository.ProveedorRepository;
import cl.aracridav.svua.shared.enums.EstadoActivo;
import cl.aracridav.svua.shared.exception.BusinessException;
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
