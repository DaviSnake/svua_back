package cl.aracridav.svua.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import cl.aracridav.svua.model.enums.MetodoDepreciacion;
import lombok.Data;

@Data
public class DepreciacionCreateRequest {

    private MetodoDepreciacion metodo;
    private BigDecimal valorInicial;
    private BigDecimal valorResidual;
    private Integer vidaUtilMeses;
    private LocalDate fechaInicio;

}
