package cl.aracridav.svua.inventario.tipoactivo.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import cl.aracridav.svua.empresa.entity.Empresa;
import cl.aracridav.svua.empresa.repository.EmpresaRepository;
import cl.aracridav.svua.inventario.tipoactivo.dto.TipoActivoCreateRequest;
import cl.aracridav.svua.inventario.tipoactivo.entity.TipoActivo;
import cl.aracridav.svua.inventario.tipoactivo.repository.TipoActivoRepository;
import cl.aracridav.svua.shared.exception.BusinessException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class TipoActivoServiceImpl implements TipoActivoService{

    private final TipoActivoRepository tipoActivoRepository;
    private final EmpresaRepository empresaRepository;

    public Optional<TipoActivo> listar(Long empresaId) {

        Empresa empresa = empresaRepository.findById(empresaId)
            .orElseThrow(() -> new BusinessException("Empresa no encontrado")
        );

        return tipoActivoRepository.findById(empresaId);
    }

    public TipoActivo crear(Long empresaId, TipoActivoCreateRequest tipoActivoCreateRequest) {

        Empresa empresa = empresaRepository.findById(empresaId)
            .orElseThrow(() -> new BusinessException("Empresa no encontrado")
        );

        TipoActivo tipoActivo = new TipoActivo();
        tipoActivo.setNombre(tipoActivoCreateRequest.getNombre());
        tipoActivo.setDescripcion(tipoActivoCreateRequest.getDescripcion());
        tipoActivo.setVidaUtilReferencialMeses(tipoActivoCreateRequest.getVidaUtilReferencialMeses());
        tipoActivo.setEmpresa(empresa);

        return tipoActivoRepository.save(tipoActivo);
    }

}
