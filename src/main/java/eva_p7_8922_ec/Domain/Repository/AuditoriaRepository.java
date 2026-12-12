package eva_p7_8922_ec.Domain.Repository;

import java.util.List;
import eva_p7_8922_ec.Domain.model.Auditoria;

public interface AuditoriaRepository {

    public void create(Auditoria auditoria);

    public List<Auditoria> readAll();
}
