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
public class Clima {

    @JsonProperty("location")
    private Locacion locacion;

    @JsonProperty("current")
    private DataClimaActual climaActual;

}
