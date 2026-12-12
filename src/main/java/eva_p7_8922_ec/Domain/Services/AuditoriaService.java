package eva_p7_8922_ec.Domain.Services;


import java.util.List;

import eva_p7_8922_ec.Domain.Repository.AuditoriaRepository;
import eva_p7_8922_ec.Domain.model.Auditoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaService {

    @Inject
    private AuditoriaRepository auditoriaRepository;


    public List<Auditoria> buscarTodos() {
        return this.auditoriaRepository.readAll();
    }

    public List<Auditoria> buscartodos2(){
        return this.auditoriaRepository.readAll();
    }
}
