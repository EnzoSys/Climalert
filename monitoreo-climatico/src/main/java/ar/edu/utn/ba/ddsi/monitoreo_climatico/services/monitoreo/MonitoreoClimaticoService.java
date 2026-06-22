package ar.edu.utn.ba.ddsi.monitoreo_climatico.services.monitoreo;

import ar.edu.utn.ba.ddsi.monitoreo_climatico.domain.entities.RegistroClimatico;
import ar.edu.utn.ba.ddsi.monitoreo_climatico.repositories.registroClimatico.RegistroClimaticoRepository;
import ar.edu.utn.ba.ddsi.monitoreo_climatico.services.WeatherApiClient;
import ar.edu.utn.ba.ddsi.monitoreo_climatico.services.dto.Clima;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;

@Service
public class MonitoreoClimaticoService {
    private final WeatherApiClient weatherApiClient;
    private final RegistroClimaticoRepository repository;

    public MonitoreoClimaticoService(WeatherApiClient weatherApiClient,
                                     RegistroClimaticoRepository repository) {
        this.weatherApiClient = weatherApiClient;
        this.repository = repository;
    }

    public void obtenerYRegistrarClimaActual() {
        try {
            Clima clima = weatherApiClient.obtenerClimaActual();
            RegistroClimatico registro = RegistroClimatico.mapearDesde(clima);
            repository.guardar(registro);
            System.out.println(">>> Registro guardado: " + registro);
        } catch (RestClientException e) {
            System.out.println("Error al consultar WeatherAPI: " + e.getMessage());
        }
    }
}
