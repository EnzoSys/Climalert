package ar.edu.utn.ba.ddsi.monitoreo_climatico;

import ar.edu.utn.ba.ddsi.monitoreo_climatico.config.RestClimaProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableConfigurationProperties(RestClimaProperties.class)
@EnableScheduling
public class MonitoreoClimaticoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MonitoreoClimaticoApplication.class, args);
	}

}
