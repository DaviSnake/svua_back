package cl.aracridav.svua.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.aracridav.svua.request.RegisterRequest;
import cl.aracridav.svua.response.UsuarioResponse;
import cl.aracridav.svua.service.UsuarioService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/svua/{empresaId}/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PreAuthorize("hasAuthority('USUARIO_CREATE')")
    @PostMapping
    public ResponseEntity<UsuarioResponse> register(@RequestBody RegisterRequest request) {

         UsuarioResponse response = usuarioService.registrarUsuario(request);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }

}
