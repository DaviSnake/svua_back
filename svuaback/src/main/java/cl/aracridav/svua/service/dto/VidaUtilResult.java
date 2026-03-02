package cl.aracridav.svua.service.dto;

import java.time.LocalDate;

import cl.aracridav.svua.model.enums.EstadoVidaUtil;
import lombok.*;

@Data
@Builder
public class VidaUtilResult {

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private int mesesTotales;
    private int mesesConsumidos;
    private int mesesRestantes;
    private double porcentajeConsumido;
    private EstadoVidaUtil estado;

}
