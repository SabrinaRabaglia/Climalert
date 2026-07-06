package ddsi._6.climalert_tarea.repositories.InMemory;

import ddsi._6.climalert_tarea.models.entities.Clima;
import ddsi._6.climalert_tarea.repositories.ClimaRepository;
import org.springframework.stereotype.Repository;
import utils.GeneradorIdSecuencial;

import java.util.List;
import java.util.Objects;

@Repository
public class ClimaRepoInMemory implements ClimaRepository {
    private final List<Clima> climas;
    private final GeneradorIdSecuencial generadorIdSecuencial = new GeneradorIdSecuencial();

    public ClimaRepoInMemory(List<Clima> climas) {
        this.climas = climas;
    }

    @Override
    public Clima save(Clima clima) {
        if ( clima.getId()==null){
            clima.setId(generadorIdSecuencial.siguiente());
            climas.add(clima);
            return clima;
        }
        delete(clima);
        climas.add(clima);
        return clima;
    }

    @Override
    public void delete(Clima clima) {
        if (clima.getId()==null){
            return  ;
        }
        climas.removeIf(c-> Objects.equals(c.getId(), clima.getId()));
    }

    @Override
    public Clima findUltimo() {
        if (climas.isEmpty()) {
            return null;
        }

        return this.climas.getLast();
    }
}
