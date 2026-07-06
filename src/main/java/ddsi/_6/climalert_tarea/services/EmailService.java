package ddsi._6.climalert_tarea.services;

import ddsi._6.climalert_tarea.models.entities.Alerta;

public interface EmailService {
    void enviar(Alerta alerta);
}
