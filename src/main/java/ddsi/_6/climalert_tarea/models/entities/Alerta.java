package ddsi._6.climalert_tarea.models.entities;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Alerta {
    private Long id;
    private Clima clima;
    private String motivo;
    private LocalDateTime fecha;

    public Alerta(Clima clima, String motivo) {
        this.clima = clima;
        this.motivo = motivo;
    }
}
