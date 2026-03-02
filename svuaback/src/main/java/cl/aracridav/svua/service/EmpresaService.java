package cl.aracridav.svua.service;

import java.util.List;

import cl.aracridav.svua.controller.dto.EmpresaCreateRequest;
import cl.aracridav.svua.model.Empresa;

public interface EmpresaService {

    Empresa crearEmpresa(EmpresaCreateRequest request);

    Empresa actualizar(Long id, Empresa empresa);

    Empresa obtenerPorId(Long id);

    List<Empresa> listar();

    void desactivar(Long id);

}
