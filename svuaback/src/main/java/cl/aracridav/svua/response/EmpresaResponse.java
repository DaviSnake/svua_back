package cl.aracridav.svua.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import cl.aracridav.svua.model.enums.TipoPlan;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmpresaResponse {

    private Long id;
    private String nombre;
    private String rut;
    private String emailContacto;
    private String telefono;
    private String direccion;
    private Boolean activa;

    private TipoPlan tipoPlan;
    private LocalDate fechaInicioPlan;
    private LocalDate fechaFinPlan;
    private Integer maxUsuarios;
    private Integer maxActivos;

    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}
