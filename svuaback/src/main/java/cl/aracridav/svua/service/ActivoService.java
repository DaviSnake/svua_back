package cl.aracridav.svua.service;

import cl.aracridav.svua.controller.dto.ActivoCreateRequest;
import cl.aracridav.svua.model.Activo;
import cl.aracridav.svua.model.enums.EstadoActivo;

public interface ActivoService {

    Activo crearActivo(ActivoCreateRequest activo);
    Activo darDeBaja(Long idActivo, String motivo);
    void actualizarEstado(Long idActivo, EstadoActivo estado);

}
