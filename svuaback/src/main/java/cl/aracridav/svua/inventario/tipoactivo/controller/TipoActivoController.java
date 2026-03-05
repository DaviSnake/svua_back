package cl.aracridav.svua.inventario.tipoactivo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.aracridav.svua.inventario.tipoactivo.dto.TipoActivoCreateRequest;
import cl.aracridav.svua.inventario.tipoactivo.entity.TipoActivo;
import cl.aracridav.svua.inventario.tipoactivo.service.TipoActivoService;
import cl.aracridav.svua.shared.util.SecurityUtils;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/v1/svua/tipos-activo")
@RequiredArgsConstructor
public class TipoActivoController {

     private final TipoActivoService tipoActivoService;

    @PreAuthorize(
        "hasRole('SUPER_ADMIN') or " +
        "(hasAuthority('TIPO_ACTIVO_CREATE')) "
    )
    @PostMapping
    public TipoActivo crear(@RequestBody TipoActivoCreateRequest request) {

        Long empresaId = SecurityUtils.getEmpresaId();

        return tipoActivoService.crear(empresaId, request);
    }

}
