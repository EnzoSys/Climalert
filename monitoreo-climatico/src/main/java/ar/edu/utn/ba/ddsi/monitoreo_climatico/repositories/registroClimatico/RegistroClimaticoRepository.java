package ar.edu.utn.ba.ddsi.monitoreo_climatico.repositories.registroClimatico;

import ar.edu.utn.ba.ddsi.monitoreo_climatico.domain.entities.RegistroClimatico;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class RegistroClimaticoRepository {

    private final List<RegistroClimatico> historial = new CopyOnWriteArrayList<>();

    public void guardar(RegistroClimatico registro) {
        historial.add(registro);
    }

    public Optional<RegistroClimatico> obtenerUltimo() {
        if (historial.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(historial.getLast());
    }

    public List<RegistroClimatico> obtenerTodos() {
        return List.copyOf(historial);
    }
}
