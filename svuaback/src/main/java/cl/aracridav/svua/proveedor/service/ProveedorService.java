package cl.aracridav.svua.proveedor.service;

import cl.aracridav.svua.proveedor.dto.request.ProveedorCreateRequest;
import cl.aracridav.svua.proveedor.dto.response.ProveedorResponse;

public interface ProveedorService {

    public ProveedorResponse registrarProveedor(Long empresaId, ProveedorCreateRequest request);

}
