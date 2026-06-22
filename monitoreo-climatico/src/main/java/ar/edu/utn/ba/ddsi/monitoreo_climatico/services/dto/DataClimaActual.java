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
public class DataClimaActual {

    @JsonProperty("last_updated")
    private String ultimaActualizacion;

    @JsonProperty("temp_c")
    private Double temperaturaC;

    @JsonProperty("humidity")
    private Integer humedad;

    @JsonProperty("condition")
    private Condicion condicion;

    @JsonProperty("feelslike_c")
    private Double sensacionTermicaC;

    @JsonProperty("wind_kph")
    private Double vientoKph;

    @JsonProperty("pressure_mb")
    private Double presionMb;
}
