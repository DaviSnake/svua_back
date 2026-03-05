package cl.aracridav.svua.inventario.tipoactivo.service;

import java.util.Optional;

import cl.aracridav.svua.inventario.tipoactivo.dto.TipoActivoCreateRequest;
import cl.aracridav.svua.inventario.tipoactivo.entity.TipoActivo;

public interface TipoActivoService {

    public Optional<TipoActivo> listar(Long empresaId);

    public TipoActivo crear(Long empresaId, TipoActivoCreateRequest tipoActivoCreateRequest);

}
