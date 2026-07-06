package ddsi._6.climalert_tarea.repositories;

import ddsi._6.climalert_tarea.models.entities.Clima;

public interface ClimaRepository {
    Clima save(Clima clima);
    void delete(Clima clima);
    Clima findUltimo ();
}
