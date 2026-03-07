package cl.aracridav.svua.multitenancy;

import org.hibernate.Filter;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

import cl.aracridav.svua.shared.util.SecurityUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Component
public class EmpresaFilter {

    @PersistenceContext
    private EntityManager entityManager;

    public void activarFiltroEmpresa() {

        Long empresaId = SecurityUtils.getEmpresaId();

        Session session = entityManager.unwrap(Session.class);

        Filter filter = session.enableFilter("empresaFilter");
        filter.setParameter("empresaId", empresaId);
    }

}
