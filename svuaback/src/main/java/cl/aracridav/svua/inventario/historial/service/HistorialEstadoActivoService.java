package cl.aracridav.svua.inventario.historial.service;

import java.util.List;

import cl.aracridav.svua.inventario.historial.entity.HistorialEstadoActivo;
import cl.aracridav.svua.shared.enums.EstadoActivo;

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
