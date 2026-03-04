package cl.aracridav.svua.proveedor.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.aracridav.svua.proveedor.dto.ProveedorCreateRequest;
import cl.aracridav.svua.proveedor.entity.Proveedor;
import cl.aracridav.svua.proveedor.service.ProveedorService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/v1/svua/proveedores")
@RequiredArgsConstructor
public class ProveedorController {

    private final ProveedorService proveedorService;

    @PostMapping
    public ResponseEntity<Proveedor> registrarProveedor(
            @RequestBody ProveedorCreateRequest request) {

        Proveedor proveedor = proveedorService.registrarProveedor(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(proveedor);
    }

}
