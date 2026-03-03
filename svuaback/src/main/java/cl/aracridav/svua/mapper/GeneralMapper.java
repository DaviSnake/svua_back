package cl.aracridav.svua.mapper;

import org.springframework.stereotype.Component;

import cl.aracridav.svua.model.Empresa;
import cl.aracridav.svua.model.Usuario;
import cl.aracridav.svua.response.EmpresaResponse;
import cl.aracridav.svua.response.UsuarioResponse;
import lombok.*;

@Component
@Builder
@Data
public class GeneralMapper {

    public UsuarioResponse mapUsuarioToResponse(Usuario usuario) {

        return UsuarioResponse.builder()
            .id(usuario.getId())
            .nombre(usuario.getNombre())
            .rol(usuario.getRol())
            .email(usuario.getEmail())
            .activo(usuario.getActivo())
            .empresaId(usuario.getEmpresa().getId())
            .empresaNombre(usuario.getEmpresa().getNombre())
            .build();
    }

    public EmpresaResponse mapEmpresaToResponse(Empresa empresa) {

        return EmpresaResponse.builder()
                .id(empresa.getId())
                .nombre(empresa.getNombre())
                .rut(empresa.getRut())
                .emailContacto(empresa.getEmailContacto())
                .telefono(empresa.getTelefono())
                .direccion(empresa.getDireccion())
                .activa(empresa.getActiva())
                .tipoPlan(empresa.getTipoPlan())
                .fechaInicioPlan(empresa.getFechaInicioPlan())
                .fechaFinPlan(empresa.getFechaFinPlan())
                .maxUsuarios(empresa.getMaxUsuarios())
                .maxActivos(empresa.getMaxActivos())
                .fechaCreacion(empresa.getFechaCreacion())
                .fechaActualizacion(empresa.getFechaActualizacion())
                .build();
    }

}
