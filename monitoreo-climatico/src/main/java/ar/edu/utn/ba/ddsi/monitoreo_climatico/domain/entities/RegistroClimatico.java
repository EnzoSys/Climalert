package ar.edu.utn.ba.ddsi.monitoreo_climatico.domain.entities;

import ar.edu.utn.ba.ddsi.monitoreo_climatico.services.dto.Clima;
import ar.edu.utn.ba.ddsi.monitoreo_climatico.services.dto.DataClimaActual;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegistroClimatico {
    private String fechaHora;
    private String ubicacion;
    private Double temperaturaC;
    private Integer humedad;
    private String condicion;
    private Double sensacionTermicaC;
    private Double vientoKph;
    private Double presionMb;

    private static final double TEMPERATURA_LIMITE = 35.0;
    private static final int HUMEDAD_LIMITE = 60;

    public boolean esCondicionCritica() {
        return temperaturaC > TEMPERATURA_LIMITE && humedad > HUMEDAD_LIMITE;
    }

    public static RegistroClimatico mapearDesde(Clima clima) {
        DataClimaActual actual = clima.getClimaActual();

        return new RegistroClimatico(
                actual.getUltimaActualizacion(),
                clima.getLocacion().getNombre(),
                actual.getTemperaturaC(),
                actual.getHumedad(),
                actual.getCondicion().getTexto(),
                actual.getSensacionTermicaC(),
                actual.getVientoKph(),
                actual.getPresionMb()
        );
    }
}
