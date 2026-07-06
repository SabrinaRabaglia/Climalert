package ddsi._6.climalert_tarea.repositories;

import ddsi._6.climalert_tarea.models.entities.Alerta;

public interface AlertaRepository {
    Alerta save(Alerta alerta);
    void delete (Alerta alerta);

    Boolean existsByClimaId(Long id);
}
