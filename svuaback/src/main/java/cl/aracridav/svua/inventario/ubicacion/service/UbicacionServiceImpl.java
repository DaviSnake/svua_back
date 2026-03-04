package cl.aracridav.svua.inventario.ubicacion.service;

import org.springframework.stereotype.Service;

import cl.aracridav.svua.inventario.ubicacion.dto.UbicacionCreateRequest;
import cl.aracridav.svua.inventario.ubicacion.entity.Ubicacion;
import cl.aracridav.svua.inventario.ubicacion.repository.UbicacionRepository;
import cl.aracridav.svua.shared.exception.BusinessException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UbicacionServiceImpl implements UbicacionService {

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
