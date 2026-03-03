package cl.aracridav.svua.service;

import cl.aracridav.svua.request.CreateEmpresaRequest;
import cl.aracridav.svua.request.CreateEmpresaWithAdminRequest;
import cl.aracridav.svua.request.UpdateEmpresaRequest;
import cl.aracridav.svua.request.UpdatePlanEmpresaRequest;
import cl.aracridav.svua.response.AuthResponse;
import cl.aracridav.svua.response.EmpresaResponse;

public interface EmpresaService {

    public EmpresaResponse registrarEmpresa(CreateEmpresaRequest request);

    public EmpresaResponse actualizarEmpresa(Long empresaId, UpdateEmpresaRequest request);

    public EmpresaResponse actualizarPlan(Long empresaId, UpdatePlanEmpresaRequest request);

    public void eliminarEmpresa(Long empresaId);

    public EmpresaResponse registrarEmpresaConAdmin(CreateEmpresaWithAdminRequest request);

    public AuthResponse onboarding(CreateEmpresaWithAdminRequest request);

}
