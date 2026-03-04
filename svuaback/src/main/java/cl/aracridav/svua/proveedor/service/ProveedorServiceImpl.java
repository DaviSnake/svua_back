package cl.aracridav.svua.proveedor.service;

import org.springframework.stereotype.Service;

import cl.aracridav.svua.proveedor.dto.ProveedorCreateRequest;
import cl.aracridav.svua.proveedor.entity.Proveedor;
import cl.aracridav.svua.proveedor.repository.ProveedorRepository;
import cl.aracridav.svua.shared.exception.BusinessException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public Proveedor registrarProveedor(ProveedorCreateRequest request) {

        if (request.getNombre() == null || request.getNombre().isBlank()) {
            throw new BusinessException("El nombre del proveedor es obligatorio");
        }

        if (request.getRut() == null || request.getRut().isBlank()) {
            throw new BusinessException("El RUT del proveedor es obligatorio");
        }

        if (proveedorRepository.existsByRut(request.getRut())) {
            throw new BusinessException("Ya existe un proveedor con ese RUT");
        }

        Proveedor proveedor = new Proveedor();
        proveedor.setNombre(request.getNombre());
        proveedor.setRut(request.getRut());
        proveedor.setContacto(request.getContacto());
        proveedor.setTelefono(request.getTelefono());
        proveedor.setEmail(request.getEmail());

        return proveedorRepository.save(proveedor);
    }

}
