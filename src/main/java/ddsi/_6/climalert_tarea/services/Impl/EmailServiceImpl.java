package ddsi._6.climalert_tarea.services.Impl;

import ddsi._6.climalert_tarea.models.entities.Alerta;
import ddsi._6.climalert_tarea.models.entities.Clima;
import ddsi._6.climalert_tarea.services.EmailService;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {
    private final JavaMailSender mailSender;

    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void enviar(Alerta alerta) {
        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(
                "admin@clima.com",
                "emergencias@clima.com",
                "meteorologia@clima.com"
        );

        message.setSubject("ALERTA CLIMÁTICA - Condiciones críticas detectadas");

        message.setText(armarCuerpo(alerta));
        System.out.println("Se armó el cuerpo del mail");

        mailSender.send(message);
        System.out.println("Se envió el mail");

    }

    private String armarCuerpo(Alerta alerta) {

        Clima clima = alerta.getClima();

        return "Se detectaron condiciones climáticas críticas:\n\n"
                + "Temperatura: " + clima.getTemperatura() + "°C\n"
                + "Humedad: " + clima.getHumedad() + "%\n"
                + "Ubicación: " + clima.getUbicacion().getNombre() + "\n"
                + "Fecha: " + alerta.getFecha();
    }
}