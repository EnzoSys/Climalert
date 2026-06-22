package ar.edu.utn.ba.ddsi.monitoreo_climatico.services.notificacion;

import ar.edu.utn.ba.ddsi.monitoreo_climatico.domain.entities.RegistroClimatico;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificacionService {
    private static final String[] DESTINATARIOS = {
            "admin@clima.com",
            "emergencias@clima.com",
            "meteorologia@clima.com"
    };

    private final JavaMailSender mailSender;

    public NotificacionService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarAlerta(RegistroClimatico registro) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(DESTINATARIOS);
        mensaje.setSubject("Alerta climática - Condiciones críticas detectadas");
        mensaje.setText(construirCuerpo(registro));
        mailSender.send(mensaje);
    }

    private String construirCuerpo(RegistroClimatico registro) {
        return """
                Se detectaron condiciones climáticas críticas.

                Fecha y hora: %s
                Ubicación: %s
                Temperatura: %.1f°C
                Humedad: %d%%
                Condición: %s
                Sensación térmica: %.1f°C
                Viento: %.1f km/h
                Presión: %.1f mb
                """.formatted(
                registro.getFechaHora(),
                registro.getUbicacion(),
                registro.getTemperaturaC(),
                registro.getHumedad(),
                registro.getCondicion(),
                registro.getSensacionTermicaC(),
                registro.getVientoKph(),
                registro.getPresionMb()
        );
    }
}
