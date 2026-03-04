package cl.aracridav.svua.inventario.historial.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.aracridav.svua.inventario.activo.entity.Activo;
import cl.aracridav.svua.inventario.activo.repository.ActivoRepository;
import cl.aracridav.svua.inventario.historial.entity.HistorialEstadoActivo;
import cl.aracridav.svua.inventario.historial.repository.HistorialEstadoActivoRepository;
import cl.aracridav.svua.shared.enums.EstadoActivo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class HistorialEstadoActivoServiceImpl implements HistorialEstadoActivoService {

    private final HistorialEstadoActivoRepository historialRepository;
    private final ActivoRepository activoRepository;

    @Override
    public HistorialEstadoActivo registrarCambioEstado(
            Long activoId,
            EstadoActivo nuevoEstado,
            String comentario) {

        Activo activo = activoRepository.findById(activoId)
                .orElseThrow(() -> 
                    new RuntimeException("Activo no encontrado"));

        // 🔎 Verificar último estado
        Optional<HistorialEstadoActivo> ultimoOpt =
                historialRepository
                        .findTopByActivoIdOrderByFechaDesc(activoId);

        if (ultimoOpt.isPresent() &&
            ultimoOpt.get().getEstado() == nuevoEstado) {

            throw new RuntimeException(
                    "El activo ya se encuentra en ese estado");
        }

        HistorialEstadoActivo historial = new HistorialEstadoActivo();
        historial.setActivo(activo);
        historial.setEstado(nuevoEstado);
        historial.setFecha(LocalDateTime.now());
        historial.setComentario(comentario);

        return historialRepository.save(historial);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HistorialEstadoActivo> 
        obtenerHistorial(Long activoId) {

        return historialRepository
                .findByActivoIdOrderByFechaAsc(activoId);
    }

    @Override
    @Transactional(readOnly = true)
    public HistorialEstadoActivo 
        obtenerUltimoEstado(Long activoId) {

        return historialRepository
                .findTopByActivoIdOrderByFechaDesc(activoId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "No existe historial para el activo"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HistorialEstadoActivo> 
        obtenerPorEstado(Long activoId, EstadoActivo estado) {

        return historialRepository
                .findByActivoIdAndEstado(activoId, estado);
    }
}