package cl.aracridav.svua.inventario.ubicacion.service;

import org.springframework.stereotype.Service;

import cl.aracridav.svua.empresa.entity.Empresa;
import cl.aracridav.svua.empresa.repository.EmpresaRepository;
import cl.aracridav.svua.inventario.ubicacion.dto.UbicacionCreateRequest;
import cl.aracridav.svua.inventario.ubicacion.entity.Ubicacion;
import cl.aracridav.svua.inventario.ubicacion.repository.UbicacionRepository;
import cl.aracridav.svua.shared.exception.BusinessException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UbicacionServiceImpl implements UbicacionService {

    private final UbicacionRepository ubicacionRepository;
    private final EmpresaRepository empresaRepository;

    public Ubicacion registrarUbicacion(Long empresaId, UbicacionCreateRequest request) {

        if (request.getNombre() == null || request.getNombre().isBlank()) {
            throw new BusinessException("El nombre de la ubicación es obligatorio");
        }

        if (ubicacionRepository.existsByNombreIgnoreCase(request.getNombre())) {
            throw new BusinessException("Ya existe una ubicación con ese nombre");
        }

        Empresa empresa = empresaRepository.findById(empresaId)
                .orElseThrow(() ->
                    new BusinessException("Empresa no encontrado"));

        Ubicacion ubicacion = new Ubicacion();
        ubicacion.setNombre(request.getNombre());
        ubicacion.setDescripcion(request.getDescripcion());
        ubicacion.setDireccion(request.getDireccion());
        ubicacion.setEmpresa(empresa);

        return ubicacionRepository.save(ubicacion);
    }

}
