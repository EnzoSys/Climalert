package ar.edu.utn.ba.ddsi.monitoreo_climatico.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix= "rest-clima")
@Data
public class RestClimaProperties {

    private String baseUrl;
    private String apiKey;
    private String ubicacion;
}
