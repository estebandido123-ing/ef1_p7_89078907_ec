package eva_p7_8922_ec.Infraestructure.Interceptor;

import java.time.LocalDateTime;

import eva_p7_8922_ec.Domain.Repository.AuditoriaRepository;
import eva_p7_8922_ec.Domain.model.Auditoria;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
@Priority(Interceptor.Priority.APPLICATION + 1)
public class AuditoriaInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception {
        LocalDateTime fechaHora = LocalDateTime.now();
        long inicio = System.currentTimeMillis();

        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();
        long tiempoEjecucion = fin - inicio;

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(context.getMethod().getName());
        auditoria.setFechaHoraEjecucion(fechaHora);
        auditoria.setTiempoEjecucionMs(tiempoEjecucion);
        auditoria.setId(null);
        auditoria.setFechaHoraEjecucion(fechaHora);


        this.auditoriaRepository.create(auditoria);
        System.out.println("Metodo Auditoria: " + auditoria.getNombreMetodo() + ", Tiempo: " + auditoria.getTiempoEjecucionMs() + " ms");

        return resultado;
    }
}
