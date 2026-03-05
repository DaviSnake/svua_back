package cl.aracridav.svua.inventario.tipoactivo.service;

import cl.aracridav.svua.inventario.tipoactivo.dto.request.TipoActivoCreateRequest;
import cl.aracridav.svua.inventario.tipoactivo.dto.response.TipoActivoResponse;

public interface TipoActivoService {

    public TipoActivoResponse crear(Long empresaId, TipoActivoCreateRequest tipoActivoCreateRequest);

}
