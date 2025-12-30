package cl.emolian.crudTareas.service;


import cl.emolian.crudTareas.model.Tarea;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TareaService {
    private List<Tarea> tareas = new ArrayList<>();
    private Long contadorId = 1L;

    public List<Tarea> listar() {
        return tareas;
    }

    public Optional<Tarea> obtenerPorId(Long id) {
        return tareas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    public Tarea crear(Tarea tarea) {
        tarea.setId(contadorId++);
        tareas.add(tarea);
        return tarea;
    }

    public Optional<Tarea> actualizar(Long id, Tarea tareaActualizada) {
        return obtenerPorId(id).map(t -> {
            t.setTitulo(tareaActualizada.getTitulo());
            t.setCompletada(tareaActualizada.isCompletada());
            return t;
        });
    }

    public boolean eliminar(Long id) {
        return tareas.removeIf(t -> t.getId().equals(id));
    }
}
