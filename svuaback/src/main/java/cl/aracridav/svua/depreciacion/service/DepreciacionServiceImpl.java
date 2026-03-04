package cl.aracridav.svua.depreciacion.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.aracridav.svua.depreciacion.dto.DepreciacionCreateRequest;
import cl.aracridav.svua.depreciacion.entity.Depreciacion;
import cl.aracridav.svua.depreciacion.entity.MetodoDepreciacion;
import cl.aracridav.svua.depreciacion.repository.DepreciacionRepository;
import cl.aracridav.svua.inventario.activo.entity.Activo;
import cl.aracridav.svua.inventario.activo.repository.ActivoRepository;
import cl.aracridav.svua.shared.exception.BusinessException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DepreciacionServiceImpl implements DepreciacionService {

    private final DepreciacionRepository repository;
    private final ActivoRepository activoRepository;

    @Override
    public Depreciacion crear(Long activoId, DepreciacionCreateRequest request) {

        Activo activo = activoRepository.findById(activoId)
                .orElseThrow(() -> new BusinessException("Activo no encontrado"));

        if (repository.existsByActivoId(activoId)) {
            throw new BusinessException("El activo ya tiene depreciación configurada");
        }

        if (request.getValorResidual().compareTo(request.getValorInicial()) >= 0) {
            throw new BusinessException("El valor residual debe ser menor que el valor inicial");
        }

        Depreciacion depreciacion = new Depreciacion();
        depreciacion.setActivo(activo);
        depreciacion.setMetodo(request.getMetodo());
        depreciacion.setValorInicial(request.getValorInicial());
        depreciacion.setValorResidual(request.getValorResidual());
        depreciacion.setVidaUtilMeses(request.getVidaUtilMeses());
        depreciacion.setFechaInicio(request.getFechaInicio());

        return repository.save(depreciacion);
    }

    @Override
    @Transactional(readOnly = true)
    public Depreciacion obtenerPorActivo(Long activoId) {
        return repository.findByActivoId(activoId)
                .orElseThrow(() -> new BusinessException("Depreciación no encontrada"));
    }

    public BigDecimal calcularMensual(Depreciacion dep) {

        return dep.getValorInicial()
                .subtract(dep.getValorResidual())
                .divide(
                    BigDecimal.valueOf(dep.getVidaUtilMeses()),
                    RoundingMode.HALF_UP
                );
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal calcularDepreciacionMensual(Long activoId) {

        Depreciacion d = obtenerPorActivo(activoId);

        if (d.getMetodo() == MetodoDepreciacion.LINEA_RECTA) {
            return d.getValorInicial()
                    .subtract(d.getValorResidual())
                    .divide(
                            BigDecimal.valueOf(d.getVidaUtilMeses()),
                            2,
                            RoundingMode.HALF_UP
                    );
        }

        throw new BusinessException("Método de depreciación no soportado");
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal calcularDepreciacionAcumulada(Long activoId) {

        Depreciacion d = obtenerPorActivo(activoId);

        long mesesTranscurridos = ChronoUnit.MONTHS.between(
                d.getFechaInicio(),
                LocalDate.now()
        );

        if (mesesTranscurridos > d.getVidaUtilMeses()) {
            mesesTranscurridos = d.getVidaUtilMeses();
        }

        BigDecimal mensual = calcularDepreciacionMensual(activoId);

        return mensual.multiply(BigDecimal.valueOf(mesesTranscurridos));
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal calcularValorLibro(Long activoId) {

        Depreciacion d = obtenerPorActivo(activoId);

        BigDecimal acumulada = calcularDepreciacionAcumulada(activoId);

        BigDecimal valorLibro = d.getValorInicial().subtract(acumulada);

        if (valorLibro.compareTo(d.getValorResidual()) < 0) {
            return d.getValorResidual();
        }

        return valorLibro;
    }
}
