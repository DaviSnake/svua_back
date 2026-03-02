package cl.aracridav.svua.service;

import java.util.List;

import cl.aracridav.svua.model.HistorialEstadoActivo;
import cl.aracridav.svua.model.enums.EstadoActivo;

public interface HistorialEstadoActivoService {

    HistorialEstadoActivo registrarCambioEstado(
            Long activoId,
            EstadoActivo nuevoEstado,
            String comentario
    );

    List<HistorialEstadoActivo> obtenerHistorial(Long activoId);

    HistorialEstadoActivo obtenerUltimoEstado(Long activoId);

    List<HistorialEstadoActivo> obtenerPorEstado(
            Long activoId,
            EstadoActivo estado
    );

}
