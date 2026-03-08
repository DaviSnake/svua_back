package cl.aracridav.svua.depreciacion.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.aracridav.svua.depreciacion.entity.DepreciacionMensual;
import cl.aracridav.svua.depreciacion.service.DepreciacionService;
import cl.aracridav.svua.inventario.activo.entity.Activo;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/v1/svua/depreciacion")
@RequiredArgsConstructor
public class DepreciacionController {

    private final DepreciacionService depreciacionService;

    // Calcular y guardar depreciaciones
    @PostMapping("/mensual/guardar")
    public List<DepreciacionMensual> calcularYGuardar(@RequestBody Activo activo) {
        return depreciacionService.calcularYGuardarDepreciacion(activo);
    }

    // Consultar depreciaciones ya calculadas de un activo
    @GetMapping("/mensual/{activoId}")
    public List<DepreciacionMensual> obtenerDepreciaciones(@PathVariable Long activoId) {
        Activo activo = new Activo();
        activo.setId(activoId);
        return depreciacionService.obtenerDepreciacionesPorActivo(activo);
    }

}
