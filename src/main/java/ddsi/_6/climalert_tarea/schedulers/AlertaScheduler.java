package ddsi._6.climalert_tarea.schedulers;

import ddsi._6.climalert_tarea.models.entities.Clima;
import ddsi._6.climalert_tarea.services.AlertaService;
import ddsi._6.climalert_tarea.services.ClimaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AlertaScheduler {
    private final ClimaService climaService;
    private final AlertaService alertaService;

    public AlertaScheduler(ClimaService climaService, AlertaService alertaService) {
        this.climaService = climaService;
        this.alertaService = alertaService;
    }

    @Scheduled(cron = "0 * * * * *") // cada 1 minuto
    public void evaluarAlertas() {
        System.out.println("Acá estoy buscando el ultimo clima que me dio la API");

        Clima ultimoClima = climaService.obtenerUltimoClima();
        System.out.println("Volví al AlertaScheduler");

        if (ultimoClima == null) return;
        System.out.println("Acá le pedí al MailSender que mande los mails");
        alertaService.evaluar(ultimoClima);
    }

}
