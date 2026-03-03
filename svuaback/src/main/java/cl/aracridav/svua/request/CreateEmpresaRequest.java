package cl.aracridav.svua.request;

import cl.aracridav.svua.model.enums.TipoPlan;
import lombok.Data;

@Data
public class CreateEmpresaRequest {

    private String nombre;
    private String rut;
    private String emailContacto;
    private String telefono;
    private String direccion;

    // Configuración inicial SaaS
    private TipoPlan tipoPlan;
    private Integer maxUsuarios;
    private Integer maxActivos;
}
