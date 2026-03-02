package cl.aracridav.svua.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.aracridav.svua.controller.dto.ActivoCreateRequest;
import cl.aracridav.svua.controller.dto.ProveedorCreateRequest;
import cl.aracridav.svua.controller.dto.UbicacionCreateRequest;
import cl.aracridav.svua.model.Activo;
import cl.aracridav.svua.model.Proveedor;
import cl.aracridav.svua.model.Ubicacion;
import cl.aracridav.svua.service.ActivoService;
import cl.aracridav.svua.service.ProveedorService;
import cl.aracridav.svua.service.UbicacionService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/v1/svua/public")
@RequiredArgsConstructor
public class svuaController {

    private final UbicacionService ubicacionService;
    private final ProveedorService proveedorService;
    private final ActivoService activoService;

    @PostMapping("/ubicaciones")
    public ResponseEntity<Ubicacion> registrarUbicacion(
            @RequestBody UbicacionCreateRequest request) {

        Ubicacion ubicacion = ubicacionService.registrarUbicacion(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ubicacion);
    }

    @PostMapping("/proveedores")
    public ResponseEntity<Proveedor> registrarProveedor(
            @RequestBody ProveedorCreateRequest request) {

        Proveedor proveedor = proveedorService.registrarProveedor(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(proveedor);
    }


    @PostMapping("/activos")
    public ResponseEntity<Activo> registrarActivo(
            @RequestBody ActivoCreateRequest request) {

        Activo activo = activoService.crearActivo(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(activo);
    }

}
