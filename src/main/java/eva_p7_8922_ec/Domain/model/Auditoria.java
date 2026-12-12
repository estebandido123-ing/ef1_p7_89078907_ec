package eva_p7_8922_ec.Domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "auditoria")
public class Auditoria {

    @Id
    @SequenceGenerator(name = "audi_seq", sequenceName = "audi_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "audi_seq")
    @Column(name = "audi_id")
    private Integer id;

    @Column(name = "audi_nombre_metodo")
    private String nombreMetodo;

    @Column(name = "audi_fecha_hora_ejecucion")
    private LocalDateTime fechaHoraEjecucion;

    @Column(name = "audi_tiempo_ejecucion_ms")
    private Long tiempoEjecucionMs;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreMetodo() {
        return nombreMetodo;
    }

    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }

    public LocalDateTime getFechaHoraEjecucion() {
        return fechaHoraEjecucion;
    }

    public void setFechaHoraEjecucion(LocalDateTime fechaHoraEjecucion) {
        this.fechaHoraEjecucion = fechaHoraEjecucion;
    }

    public Long getTiempoEjecucionMs() {
        return tiempoEjecucionMs;
    }

    public void setTiempoEjecucionMs(Long tiempoEjecucionMs) {
        this.tiempoEjecucionMs = tiempoEjecucionMs;
    }

    @Override
    public String toString() {
        return "Auditoria [id=" + id + ", nombreMetodo=" + nombreMetodo
                + ", fechaHoraEjecucion=" + fechaHoraEjecucion
                + ", tiempoEjecucionMs=" + tiempoEjecucionMs + " ms]";
    }
}
