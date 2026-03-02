package cl.aracridav.svua.service;

import org.springframework.stereotype.Service;

import cl.aracridav.svua.controller.dto.UbicacionCreateRequest;
import cl.aracridav.svua.exception.BusinessException;
import cl.aracridav.svua.model.Ubicacion;
import cl.aracridav.svua.repository.UbicacionRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UbicacionService {

    private final UbicacionRepository ubicacionRepository;

    public Ubicacion registrarUbicacion(UbicacionCreateRequest request) {

        if (request.getNombre() == null || request.getNombre().isBlank()) {
            throw new BusinessException("El nombre de la ubicación es obligatorio");
        }

        if (ubicacionRepository.existsByNombreIgnoreCase(request.getNombre())) {
            throw new BusinessException("Ya existe una ubicación con ese nombre");
        }

        Ubicacion ubicacion = new Ubicacion();
        ubicacion.setNombre(request.getNombre());
        ubicacion.setDescripcion(request.getDescripcion());
        ubicacion.setDireccion(request.getDireccion());

        return ubicacionRepository.save(ubicacion);
    }

}
