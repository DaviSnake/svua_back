package cl.aracridav.svua.mantenimiento.repuesto.service;

import java.util.List;

import cl.aracridav.svua.mantenimiento.repuesto.dto.request.RepuestoRequest;
import cl.aracridav.svua.mantenimiento.repuesto.dto.response.RepuestoResponse;

public interface RepuestoService {

    RepuestoResponse crear(RepuestoRequest request);

    List<RepuestoResponse> listar();

    RepuestoResponse obtener(Long id);

    RepuestoResponse actualizar(Long id, RepuestoRequest request);

    void eliminar(Long id);

}
