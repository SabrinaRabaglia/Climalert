package ddsi._6.climalert_tarea.repositories.InMemory;

import ddsi._6.climalert_tarea.models.entities.Alerta;
import ddsi._6.climalert_tarea.repositories.AlertaRepository;
import org.springframework.stereotype.Repository;
import utils.GeneradorIdSecuencial;

import java.util.List;
import java.util.Objects;

@Repository
public class AlertaRepoInMemory implements AlertaRepository {
    private final List<Alerta> alertas;
    private final GeneradorIdSecuencial generadorIdSecuencial = new GeneradorIdSecuencial();

    public AlertaRepoInMemory(List<Alerta> alertas) {
        this.alertas = alertas;
    }

    @Override
    public Alerta save(Alerta alerta) {
        if(alerta.getId() == null){
            alerta.setId(generadorIdSecuencial.siguiente());
            alertas.add(alerta);
            return alerta;
        }
        delete(alerta);
        alertas.add(alerta);
        return alerta;
    }

    @Override
    public void delete(Alerta alerta) {
        if (alerta.getId() == null){
            return;
        }
        alertas.removeIf(a-> Objects.equals(a.getId(), alerta.getId()));

    }

    @Override
    public Boolean existsByClimaId(Long id) {//id del clima

        return this.alertas.stream().map(a->a.getClima().getId()).toList().contains(id);
    }

}
