package cl.aracridav.svua.service;

import java.math.BigDecimal;

import cl.aracridav.svua.controller.dto.DepreciacionCreateRequest;
import cl.aracridav.svua.model.Depreciacion;

public interface DepreciacionService {

    Depreciacion crear(Long activoId, DepreciacionCreateRequest request);

    BigDecimal calcularDepreciacionMensual(Long activoId);

    BigDecimal calcularMensual(Depreciacion dep);

    BigDecimal calcularDepreciacionAcumulada(Long activoId);

    BigDecimal calcularValorLibro(Long activoId);

    Depreciacion obtenerPorActivo(Long activoId);

}
