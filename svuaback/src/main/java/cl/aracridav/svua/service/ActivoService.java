package cl.aracridav.svua.service;

import cl.aracridav.svua.model.Activo;
import cl.aracridav.svua.model.enums.EstadoActivo;
import cl.aracridav.svua.request.ActivoCreateRequest;

public interface ActivoService {

    Activo crearActivo(ActivoCreateRequest activo);
    Activo darDeBaja(Long idActivo, String motivo);
    void actualizarEstado(Long idActivo, EstadoActivo estado);

}
