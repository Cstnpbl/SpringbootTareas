package com.utn.tareas.service;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import com.utn.tareas.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    @Value("${app.nombre}")
    private String nombreApp;

    @Value("${app.max-tareas}")
    private int maxTareas;

    @Value("${app.mostrar-estadisticas}")
    private boolean mostrarEstadisticas;

    @Value("${app.mostrar-codigo}")
    private boolean mostrarCodigo;

    // Inyección por constructor (buena práctica)
    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    /**
     * Agrega una nueva tarea
     * @param descripcion la descripción de la tarea
     * @param prioridad la prioridad de la tarea
     * @return la tarea creada
     * @throws IllegalStateException si se supera el máximo de tareas permitidas
     */
    public Tarea agregarTarea(String descripcion, Prioridad prioridad) {
        // Validar que no se supere el máximo de tareas
        if (tareaRepository.obtenerTodas().size() >= maxTareas) {
            throw new IllegalStateException(
                    String.format("No se puede agregar más tareas. Máximo permitido: %d", maxTareas)
            );
        }

        Tarea tarea = new Tarea();
        tarea.setDescripcion(descripcion);
        tarea.setPrioridad(prioridad);
        tarea.setCompletada(false);
        return tareaRepository.guardar(tarea);
    }

    /**
     * Lista todas las tareas
     * @return lista de todas las tareas
     */
    public List<Tarea> listarTodas() {
        return tareaRepository.obtenerTodas();
    }

    /**
     * Lista solo las tareas pendientes (no completadas)
     * @return lista de tareas pendientes
     */
    public List<Tarea> listarPendientes() {
        return tareaRepository.obtenerTodas().stream()
                .filter(tarea -> !tarea.getCompletada())
                .collect(Collectors.toList());
    }

    /**
     * Lista solo las tareas completadas
     * @return lista de tareas completadas
     */
    public List<Tarea> listarCompletadas() {
        return tareaRepository.obtenerTodas().stream()
                .filter(Tarea::getCompletada)
                .collect(Collectors.toList());
    }

    /**
     * Marca una tarea como completada
     * @param id el ID de la tarea
     * @return true si se marcó correctamente, false si no se encontró
     */
    public boolean marcarComoCompletada(Long id) {
        return tareaRepository.buscarPorId(id)
                .map(tarea -> {
                    tarea.setCompletada(true);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Obtiene estadísticas de las tareas
     * @return String formateado con estadísticas
     */
    public String obtenerEstadisticas() {
        List<Tarea> todas = tareaRepository.obtenerTodas();
        long total = todas.size();
        long completadas = todas.stream()
                .filter(Tarea::getCompletada)
                .count();
        long pendientes = total - completadas;

        return String.format(
                "=== Estadísticas de Tareas ===%n" +
                "Total: %d%n" +
                "Completadas: %d%n" +
                "Pendientes: %d%n" +
                "Porcentaje completado: %.1f%%%n",
                total, completadas, pendientes,
                total > 0 ? (completadas * 100.0 / total) : 0.0
        );
    }

    /**
     * Imprime las propiedades de configuración
     */
    public void imprimirPropiedadesConfiguracion() {
        System.out.println("=== Propiedades de Configuración ===");
        System.out.println("Nombre de la aplicación: " + nombreApp);
        System.out.println("Máximo de tareas permitidas: " + maxTareas);
        System.out.println("Mostrar estadísticas: " + mostrarEstadisticas);
        System.out.println("Mostrar código: " + mostrarCodigo);
        System.out.println("=====================================");
    }

    /**
     * Obtiene las propiedades de configuración como String
     * @return String formateado con las propiedades
     */
    public String obtenerPropiedadesConfiguracion() {
        return String.format(
                "=== Propiedades de Configuración ===%n" +
                "Nombre de la aplicación: %s%n" +
                "Máximo de tareas permitidas: %d%n" +
                "Mostrar estadísticas: %s%n" +
                "Mostrar código: %s%n" +
                "=====================================%n",
                nombreApp, maxTareas, mostrarEstadisticas, mostrarCodigo
        );
    }
}
