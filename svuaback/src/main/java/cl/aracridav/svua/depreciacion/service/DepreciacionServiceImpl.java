package cl.aracridav.svua.depreciacion.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.aracridav.svua.depreciacion.entity.DepreciacionMensual;
import cl.aracridav.svua.depreciacion.repository.DepreciacionMensualRepository;
import cl.aracridav.svua.empresa.entity.Empresa;
import cl.aracridav.svua.empresa.repository.EmpresaRepository;
import cl.aracridav.svua.inventario.activo.entity.Activo;
import cl.aracridav.svua.shared.exception.BusinessException;
import cl.aracridav.svua.shared.util.SecurityUtils;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DepreciacionServiceImpl implements DepreciacionService {

    private final DepreciacionMensualRepository depreciacionMensualRepository;
    private final EmpresaRepository empresaRepository;

    @Override
    public List<DepreciacionMensual> calcularYGuardarDepreciacion(Activo activo) {
        List<DepreciacionMensual> lista = new ArrayList<>();

        Long empresaId = SecurityUtils.getEmpresaId();

        Empresa empresa = empresaRepository.findById(empresaId)
            .orElseThrow(() -> new BusinessException("Empresa no encontrada"));

        double costo = activo.getValorAdquisicion();
        double valorResidual = activo.getValorResidual();
        int vidaUtilMeses = activo.getVidaUtilMeses();

        double depreciacionMensual = (costo - valorResidual) / vidaUtilMeses;
        double depreciacionAcumulada = 0;
        double valorContable = costo;

        for (int mes = 1; mes <= vidaUtilMeses; mes++) {
            depreciacionAcumulada += depreciacionMensual;
            valorContable -= depreciacionMensual;

            if (valorContable < valorResidual) {
                valorContable = valorResidual;
            }

            DepreciacionMensual dep = new DepreciacionMensual();
            dep.setActivo(activo);
            dep.setMes(mes);;
            dep.setDepreciacionMensual(depreciacionMensual);
            dep.setDepreciacionAcumulada(depreciacionAcumulada);
            dep.setValorContable(valorContable);
            dep.setEmpresa(empresa);

            lista.add(dep);
        }

        // Guardar todas las depreciaciones en la base de datos
        depreciacionMensualRepository.saveAll(lista);

        return lista;
    }

    @Override
    public List<DepreciacionMensual> obtenerDepreciacionesPorActivo(Activo activo) {
        return depreciacionMensualRepository.findByActivoOrderByMesAsc(activo);
    }
   
}
