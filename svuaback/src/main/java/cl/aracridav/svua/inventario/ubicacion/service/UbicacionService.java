package cl.aracridav.svua.inventario.ubicacion.service;

import cl.aracridav.svua.inventario.ubicacion.dto.UbicacionCreateRequest;
import cl.aracridav.svua.inventario.ubicacion.entity.Ubicacion;

public interface UbicacionService {

    public Ubicacion registrarUbicacion(Long empresaId, UbicacionCreateRequest request);

}
