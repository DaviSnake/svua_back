package cl.aracridav.svua.service;

import org.springframework.stereotype.Service;

import cl.aracridav.svua.controller.dto.ProveedorCreateRequest;
import cl.aracridav.svua.exception.BusinessException;
import cl.aracridav.svua.model.Proveedor;
import cl.aracridav.svua.repository.ProveedorRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProveedorService {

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
