package ddsi._6.climalert_tarea.services;

import ddsi._6.climalert_tarea.models.entities.Clima;

public interface AlertaService {
    void evaluar(Clima ultimoClima);
}
