package cl.aracridav.svua.inventario.ubicacion.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.aracridav.svua.inventario.ubicacion.dto.UbicacionCreateRequest;
import cl.aracridav.svua.inventario.ubicacion.entity.Ubicacion;
import cl.aracridav.svua.inventario.ubicacion.service.UbicacionService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/v1/svua/ubicaciones")
@RequiredArgsConstructor
public class UbicacionController {

    private final UbicacionService ubicacionService;

    @PostMapping("/ubicaciones")
    public ResponseEntity<Ubicacion> registrarUbicacion(
            @RequestBody UbicacionCreateRequest request) {

        Ubicacion ubicacion = ubicacionService.registrarUbicacion(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ubicacion);
    }

}
