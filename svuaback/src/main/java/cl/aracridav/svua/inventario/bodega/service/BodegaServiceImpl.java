package cl.aracridav.svua.inventario.bodega.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.aracridav.svua.empresa.entity.Empresa;
import cl.aracridav.svua.empresa.repository.EmpresaRepository;
import cl.aracridav.svua.inventario.bodega.dto.request.BodegaRequest;
import cl.aracridav.svua.inventario.bodega.dto.response.BodegaResponse;
import cl.aracridav.svua.inventario.bodega.entity.Bodega;
import cl.aracridav.svua.inventario.bodega.repository.BodegaRepository;
import cl.aracridav.svua.shared.exception.BusinessException;
import cl.aracridav.svua.shared.mappers.GeneralMapper;
import cl.aracridav.svua.shared.util.SecurityUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class BodegaServiceImpl implements BodegaService {

    private final BodegaRepository repository;
    private final GeneralMapper generalMapper;
    private final EmpresaRepository empresaRepository;


    @Override
    public BodegaResponse crear(BodegaRequest request) {

        Long empresaId = SecurityUtils.getEmpresaId();

        Empresa empresa = empresaRepository.findById(empresaId)
            .orElseThrow(() -> new BusinessException("Empresa no encontrada"));

        Bodega bodega = new Bodega();
        bodega.setNombre(request.getNombre());
        bodega.setUbicacionFisica(request.getUbicacionFisica());
        bodega.setActiva(true);
        bodega.setEmpresa(empresa);

        Bodega bodegaGuardada = repository.save(bodega);

        return generalMapper.mapBodegaResponse(bodegaGuardada);
    }

    @Override
    public List<BodegaResponse> listar() {

        Long empresaId = SecurityUtils.getEmpresaId();

        Empresa empresa = empresaRepository.findById(empresaId)
            .orElseThrow(() -> new BusinessException("Empresa no encontrada"));

        return repository.findByEmpresaId(empresa.getId())
            .stream()
            .map(generalMapper::mapBodegaResponse)
            .toList();
    }

    @Override
    public BodegaResponse obtener(Long id) {

        Bodega bodega = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bodega no encontrada"));

        return generalMapper.mapBodegaResponse(bodega);
    }

    @Override
    public BodegaResponse actualizar(Long id, BodegaRequest request) {

        Bodega bodega = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bodega no encontrada"));

        bodega.setNombre(request.getNombre());
        bodega.setUbicacionFisica(request.getUbicacionFisica());

        repository.save(bodega);

        return generalMapper.mapBodegaResponse(bodega);
    }

    @Override
    public void eliminar(Long id) {

        Bodega bodega = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bodega no encontrada"));

        bodega.setActiva(false);

        repository.delete(bodega);

    }


}
