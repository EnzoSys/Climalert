package ar.edu.utn.ba.ddsi.monitoreo_climatico.services.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Locacion {

    @JsonProperty("name")
    private String nombre;

    @JsonProperty("region")
    private String region;

    @JsonProperty("country")
    private String pais;

    @JsonProperty("localtime")
    private String tiempoActual;
}
