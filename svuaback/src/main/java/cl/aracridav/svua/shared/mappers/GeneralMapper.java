package cl.aracridav.svua.shared.mappers;

import org.springframework.stereotype.Component;

import cl.aracridav.svua.empresa.dto.response.EmpresaResponse;
import cl.aracridav.svua.empresa.entity.Empresa;
import cl.aracridav.svua.inventario.activo.dto.response.ActivoResponse;
import cl.aracridav.svua.inventario.activo.dto.response.EmpresaDTO;
import cl.aracridav.svua.inventario.activo.dto.response.ProveedorDTO;
import cl.aracridav.svua.inventario.activo.dto.response.TipoActivoDTO;
import cl.aracridav.svua.inventario.activo.dto.response.UbicacionDTO;
import cl.aracridav.svua.inventario.activo.entity.Activo;
import cl.aracridav.svua.inventario.tipoactivo.dto.response.TipoActivoResponse;
import cl.aracridav.svua.inventario.tipoactivo.entity.TipoActivo;
import cl.aracridav.svua.inventario.ubicacion.dto.response.UbicacionResponse;
import cl.aracridav.svua.inventario.ubicacion.entity.Ubicacion;
import cl.aracridav.svua.proveedor.dto.response.ProveedorResponse;
import cl.aracridav.svua.proveedor.entity.Proveedor;
import cl.aracridav.svua.usuario.dto.response.UsuarioResponse;
import cl.aracridav.svua.usuario.entity.Usuario;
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

    public TipoActivoResponse mapTipoActivoResponse (TipoActivo tipoActivo){
        
        return TipoActivoResponse.builder()
            .id(tipoActivo.getId())
            .nombre(tipoActivo.getNombre())
            .descripcion(tipoActivo.getDescripcion())
            .vidaUtilReferencialMeses(tipoActivo.getVidaUtilReferencialMeses())
            .empresa(tipoActivo.getEmpresa())
            .build();
    }

    public UbicacionResponse mapUbicacionResponse (Ubicacion ubicacion){
        
        return UbicacionResponse.builder()
            .id(ubicacion.getId())
            .nombre(ubicacion.getNombre())
            .descripcion(ubicacion.getDescripcion())
            .direccion(ubicacion.getDireccion())
            .empresa(ubicacion.getEmpresa())
            .build();
    }

    public ProveedorResponse mapProeedorResponse (Proveedor proveedor){
        
        return ProveedorResponse.builder()
            .id(proveedor.getId())
            .nombre(proveedor.getNombre())
            .rut(proveedor.getRut())
            .contacto(proveedor.getContacto())
            .telefono(proveedor.getTelefono())
            .email(proveedor.getEmail())
            .empresa(proveedor.getEmpresa())
            .build();
    }

    public ActivoResponse mapActivoResponse (Activo activo){
        
        TipoActivoDTO tipoActivoDTO = TipoActivoDTO.builder()
            .id(activo.getTipoActivo().getId())
            .nombre(activo.getTipoActivo().getNombre())
            .vidaUtilReferencialMeses(activo.getTipoActivo().getVidaUtilReferencialMeses())
            .build();

        UbicacionDTO ubicacionDTO = UbicacionDTO.builder()
            .id(activo.getUbicacion().getId())
            .nombre(activo.getUbicacion().getNombre())
            .build();
        
        ProveedorDTO proveedorDTO = ProveedorDTO.builder()
            .id(activo.getProveedor().getId())
            .nombre(activo.getProveedor().getNombre())
            .contacto(activo.getProveedor().getContacto())
            .build();

        EmpresaDTO empresaDTO = EmpresaDTO.builder()
            .id(activo.getEmpresa().getId())
            .rut(activo.getEmpresa().getRut())
            .nombre(activo.getEmpresa().getNombre())
            .telefono(activo.getEmpresa().getTelefono())
            .emailContacto(activo.getEmpresa().getEmailContacto())
            .tipoPlan(activo.getEmpresa().getTipoPlan())
            .build();

        return ActivoResponse.builder()
            .id(activo.getId())
            .codigoInterno(activo.getCodigoInterno())
            .nombre(activo.getNombre())
            .descripcion(activo.getDescripcion())
            .marca(activo.getMarca())
            .modelo(activo.getModelo())
            .numeroSerie(activo.getNumeroSerie())
            .fechaAdquisicion(activo.getFechaAdquisicion())
            .valorAdquisicion(activo.getValorAdquisicion())
            .vidaUtilMeses(activo.getVidaUtilMeses())
            .estadoActual(activo.getEstadoActual())
            .tipoActivo(tipoActivoDTO)
            .ubicacion(ubicacionDTO)
            .proveedor(proveedorDTO)
            .empresa(empresaDTO)
            .build();
    }


}
