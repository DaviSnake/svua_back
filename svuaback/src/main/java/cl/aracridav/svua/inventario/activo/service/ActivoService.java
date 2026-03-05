package cl.aracridav.svua.inventario.activo.service;

import cl.aracridav.svua.inventario.activo.dto.ActivoCreateRequest;
import cl.aracridav.svua.inventario.activo.entity.Activo;
import cl.aracridav.svua.shared.enums.EstadoActivo;

public interface ActivoService {

    Activo crearActivo(Long empresaId, ActivoCreateRequest activo);
    Activo darDeBaja(Long idActivo, String motivo);
    void actualizarEstado(Long idActivo, EstadoActivo estado);

}
