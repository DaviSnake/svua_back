package cl.aracridav.svua.proveedor.service;

import cl.aracridav.svua.proveedor.dto.ProveedorCreateRequest;
import cl.aracridav.svua.proveedor.entity.Proveedor;

public interface ProveedorService {

    public Proveedor registrarProveedor(Long empresaId, ProveedorCreateRequest request);

}
