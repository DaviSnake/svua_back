package cl.aracridav.svua.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.aracridav.svua.controller.dto.EmpresaCreateRequest;
import cl.aracridav.svua.model.Empresa;
import cl.aracridav.svua.service.EmpresaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/svua/public/empresas")
public class EmpresaController {

    private final EmpresaService empresaService;

    @PreAuthorize("hasAuthority('EMPRESA_CREATE')")
    @PostMapping
    public ResponseEntity<Empresa> registrarEmpresa(
            @RequestBody EmpresaCreateRequest request) {

        Empresa empresa = empresaService.crearEmpresa(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(empresa);
    }

}
