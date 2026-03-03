package cl.aracridav.svua.request;

import cl.aracridav.svua.model.enums.TipoPlan;
import lombok.Data;

@Data
public class CreateEmpresaWithAdminRequest {

    // Empresa
    private String nombre;
    private String rut;
    private String emailContacto;
    private String telefono;
    private String direccion;
    private TipoPlan tipoPlan;

    // Admin inicial
    private String adminNombre;
    private String adminEmail;
    private String adminPassword;
}
