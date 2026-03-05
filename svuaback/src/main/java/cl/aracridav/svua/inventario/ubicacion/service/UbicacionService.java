package cl.aracridav.svua.inventario.ubicacion.service;

import cl.aracridav.svua.inventario.ubicacion.dto.request.UbicacionCreateRequest;
import cl.aracridav.svua.inventario.ubicacion.dto.response.UbicacionResponse;

public interface UbicacionService {

    public UbicacionResponse registrarUbicacion(Long empresaId, UbicacionCreateRequest request);

}
