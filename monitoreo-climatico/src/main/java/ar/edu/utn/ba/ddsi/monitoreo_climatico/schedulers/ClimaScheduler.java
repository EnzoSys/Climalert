package ar.edu.utn.ba.ddsi.monitoreo_climatico.schedulers;

import ar.edu.utn.ba.ddsi.monitoreo_climatico.services.alerta.AlertaClimaticaService;
import ar.edu.utn.ba.ddsi.monitoreo_climatico.services.monitoreo.MonitoreoClimaticoService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClimaScheduler {

    private final MonitoreoClimaticoService monitoreoClimaticoService;
    private final AlertaClimaticaService alertaClimaticaService;

    public ClimaScheduler(MonitoreoClimaticoService monitoreoClimaticoService,
                          AlertaClimaticaService alertaClimaticaService){
        this.monitoreoClimaticoService = monitoreoClimaticoService;
        this.alertaClimaticaService = alertaClimaticaService;
    }

    @Scheduled(fixedRate = 300000) // 5 minutos en milisegundos
    public void recolectarClima() {
        monitoreoClimaticoService.obtenerYRegistrarClimaActual();
    }

    @Scheduled(fixedRate = 60000) // 1 minuto
    public void evaluarAlertas() {
        alertaClimaticaService.evaluarYNotificarSiCorresponde();
    }
}
