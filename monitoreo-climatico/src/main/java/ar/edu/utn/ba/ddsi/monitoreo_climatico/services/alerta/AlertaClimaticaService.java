package ar.edu.utn.ba.ddsi.monitoreo_climatico.services.alerta;

import ar.edu.utn.ba.ddsi.monitoreo_climatico.domain.entities.RegistroClimatico;
import ar.edu.utn.ba.ddsi.monitoreo_climatico.repositories.registroClimatico.RegistroClimaticoRepository;
import ar.edu.utn.ba.ddsi.monitoreo_climatico.services.notificacion.NotificacionService;
import org.springframework.stereotype.Service;

@Service

public class AlertaClimaticaService {

    private final RegistroClimaticoRepository repository;
    private final NotificacionService notificacionService;

    public AlertaClimaticaService(RegistroClimaticoRepository repository,
                                  NotificacionService notificacionService){
        this.repository = repository;
        this.notificacionService = notificacionService;
    }

    public void evaluarYNotificarSiCorresponde(){
        repository.obtenerUltimo()
                .filter(RegistroClimatico::esCondicionCritica)
                .ifPresent(notificacionService::enviarAlerta);
    }
}
