package ddsi._6.climalert_tarea.services.Impl;

import ddsi._6.climalert_tarea.models.entities.Alerta;
import ddsi._6.climalert_tarea.models.entities.Clima;
import ddsi._6.climalert_tarea.repositories.AlertaRepository;
import ddsi._6.climalert_tarea.services.AlertaService;
import ddsi._6.climalert_tarea.services.EmailService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AlertaServiceImpl implements AlertaService {
    private final AlertaRepository alertaRepository;
    private final EmailService emailService;


    @Value("${temperatura.maxima}")
    private double temperaturaMaxima;

    @Value("${humedad.maxima}")
    private double humedadMaxima;

    public AlertaServiceImpl(AlertaRepository alertaRepository, EmailService emailService) {
        this.alertaRepository = alertaRepository;
        this.emailService = emailService;
    }

    @Override
    public void evaluar(Clima ultimoClima) {
        if (ultimoClima.getHumedad() > humedadMaxima && ultimoClima.getTemperatura()>temperaturaMaxima){
            if (alertaRepository.existsByClimaId(ultimoClima.getId())) {
                return;
            }

            Alerta alerta = new Alerta(ultimoClima, "Condiciones climáticas inusuales");
            alerta.setFecha(LocalDateTime.now());
            alerta = alertaRepository.save(alerta);
            this.emailService.enviar(alerta);


        }
    }
}
