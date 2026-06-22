package ar.edu.utn.ba.ddsi.monitoreo_climatico.services;

import ar.edu.utn.ba.ddsi.monitoreo_climatico.config.RestClimaProperties;
import ar.edu.utn.ba.ddsi.monitoreo_climatico.services.dto.Clima;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Component
public class WeatherApiClient {

    private final RestTemplate restTemplate;
    private final RestClimaProperties properties;

    public WeatherApiClient(RestTemplate restTemplate, RestClimaProperties properties) {
        this.restTemplate = restTemplate;
        this.properties = properties;
    }

    public Clima obtenerClimaActual(){
        URI uri = UriComponentsBuilder
                .fromUriString(properties.getBaseUrl() + "/current.json")
                .queryParam("key", properties.getApiKey())
                .queryParam("q", properties.getUbicacion())
                .build()
                .toUri();

        return restTemplate.getForObject(uri, Clima.class);
    }

}
