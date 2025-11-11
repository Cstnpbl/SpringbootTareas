package com.utn.tareas.repository;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class TareaRepository {

    private List<Tarea> tareas;
    private Long nextId;

    public TareaRepository() {
        tareas = new ArrayList<>();
        nextId = 1L;

        // Inicializar con tareas de ejemplo
        Tarea tarea1 = new Tarea();
        tarea1.setId(nextId++);
        tarea1.setDescripcion("Completar el proyecto de Spring Boot");
        tarea1.setCompletada(false);
        tarea1.setPrioridad(Prioridad.ALTA);
        tareas.add(tarea1);

        Tarea tarea2 = new Tarea();
        tarea2.setId(nextId++);
        tarea2.setDescripcion("Revisar documentación de API REST");
        tarea2.setCompletada(false);
        tarea2.setPrioridad(Prioridad.MEDIA);
        tareas.add(tarea2);

        Tarea tarea3 = new Tarea();
        tarea3.setId(nextId++);
        tarea3.setDescripcion("Escribir pruebas unitarias");
        tarea3.setCompletada(true);
        tarea3.setPrioridad(Prioridad.ALTA);
        tareas.add(tarea3);

        Tarea tarea4 = new Tarea();
        tarea4.setId(nextId++);
        tarea4.setDescripcion("Actualizar dependencias del proyecto");
        tarea4.setCompletada(false);
        tarea4.setPrioridad(Prioridad.BAJA);
        tareas.add(tarea4);

        Tarea tarea5 = new Tarea();
        tarea5.setId(nextId++);
        tarea5.setDescripcion("Preparar presentación del sprint");
        tarea5.setCompletada(false);
        tarea5.setPrioridad(Prioridad.MEDIA);
        tareas.add(tarea5);
    }

    /**
     * Guarda una nueva tarea generando un ID automático
     * @param tarea la tarea a guardar
     * @return la tarea guardada con su ID asignado
     */
    public Tarea guardar(Tarea tarea) {
        tarea.setId(nextId++);
        tareas.add(tarea);
        return tarea;
    }

    /**
     * Obtiene todas las tareas
     * @return lista de todas las tareas
     */
    public List<Tarea> obtenerTodas() {
        return new ArrayList<>(tareas);
    }

    /**
     * Busca una tarea por su ID
     * @param id el ID de la tarea
     * @return Optional con la tarea si existe, vacío si no
     */
    public Optional<Tarea> buscarPorId(Long id) {
        return tareas.stream()
                .filter(tarea -> tarea.getId().equals(id))
                .findFirst();
    }

    /**
     * Elimina una tarea por su ID
     * @param id el ID de la tarea a eliminar
     * @return true si se eliminó, false si no se encontró
     */
    public boolean eliminarPorId(Long id) {
        return tareas.removeIf(tarea -> tarea.getId().equals(id));
    }
}
