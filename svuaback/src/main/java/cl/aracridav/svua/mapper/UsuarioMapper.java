package cl.aracridav.svua.mapper;

import org.springframework.stereotype.Component;

import cl.aracridav.svua.model.Usuario;
import cl.aracridav.svua.response.UsuarioResponse;
import lombok.*;

@Component
@Builder
@Data
public class UsuarioMapper {

    public UsuarioResponse toResponse(Usuario usuario) {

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

}
