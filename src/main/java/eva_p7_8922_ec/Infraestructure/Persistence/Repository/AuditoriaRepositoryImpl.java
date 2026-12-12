package eva_p7_8922_ec.Infraestructure.Persistence.Repository;


import java.util.List;

import eva_p7_8922_ec.Domain.Repository.AuditoriaRepository;
import eva_p7_8922_ec.Domain.model.Auditoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Inject

    private EntityManager entityManager;


    @Override
    public void create(Auditoria auditoria) {
        this.entityManager.persist(auditoria);


    }

    @Override
    public List<Auditoria> readAll() {
        TypedQuery<Auditoria> query = this.entityManager.createQuery("SELECT a FROM Auditoria a", Auditoria.class);
        return query.getResultList();


    }
}