package com.utn.tareas;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import com.utn.tareas.service.MensajeService;
import com.utn.tareas.service.TareaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class TareasApplication implements CommandLineRunner {

	private final TareaService tareaService;
	private final MensajeService mensajeService;

	// Inyección por constructor
	public TareasApplication(TareaService tareaService, MensajeService mensajeService) {
		this.tareaService = tareaService;
		this.mensajeService = mensajeService;
	}

	public static void main(String[] args) {
		SpringApplication.run(TareasApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// 1. Mostrar mensaje de bienvenida
		mensajeService.mostrarBienvenida();

		// 2. Mostrar la configuración actual
		mensajeService.mostrarTituloSeccion("Configuración Actual");
		tareaService.imprimirPropiedadesConfiguracion();

		// 3. Listar todas las tareas iniciales
		mensajeService.mostrarTituloSeccion("Tareas Iniciales");
		List<Tarea> tareasIniciales = tareaService.listarTodas();
		mostrarListaTareas(tareasIniciales);

		// 4. Agregar una nueva tarea
		mensajeService.mostrarTituloSeccion("Agregando Nueva Tarea");
		try {
			Tarea nuevaTarea = tareaService.agregarTarea(
					"Implementar funcionalidad de profiles en Spring Boot",
					Prioridad.ALTA
			);
			System.out.println("✓ Tarea agregada exitosamente:");
			System.out.println("  ID: " + nuevaTarea.getId());
			System.out.println("  Descripción: " + nuevaTarea.getDescripcion());
			System.out.println("  Prioridad: " + nuevaTarea.getPrioridad());
		} catch (IllegalStateException e) {
			System.out.println("✗ Error: " + e.getMessage());
		}

		// 5. Listar tareas pendientes
		mensajeService.mostrarTituloSeccion("Tareas Pendientes");
		List<Tarea> tareasPendientes = tareaService.listarPendientes();
		mostrarListaTareas(tareasPendientes);

		// 6. Marcar una tarea como completada
		mensajeService.mostrarTituloSeccion("Marcando Tarea como Completada");
		Long idTareaACompletar = 2L;
		boolean resultado = tareaService.marcarComoCompletada(idTareaACompletar);
		if (resultado) {
			System.out.println("✓ Tarea ID " + idTareaACompletar + " marcada como completada");
		} else {
			System.out.println("✗ No se encontró la tarea con ID " + idTareaACompletar);
		}

		// 7. Mostrar estadísticas
		mensajeService.mostrarTituloSeccion("Estadísticas de Tareas");
		System.out.print(tareaService.obtenerEstadisticas());

		// 8. Listar tareas completadas
		mensajeService.mostrarTituloSeccion("Tareas Completadas");
		List<Tarea> tareasCompletadas = tareaService.listarCompletadas();
		mostrarListaTareas(tareasCompletadas);

		// 9. Mostrar mensaje de despedida
		mensajeService.mostrarSeparador();
		mensajeService.mostrarDespedida();
	}

	/**
	 * Método auxiliar para mostrar una lista de tareas
	 */
	private void mostrarListaTareas(List<Tarea> tareas) {
		if (tareas.isEmpty()) {
			System.out.println("  (No hay tareas para mostrar)");
			return;
		}

		System.out.println("Total: " + tareas.size() + " tarea(s)\n");
		for (Tarea tarea : tareas) {
			String estado = tarea.getCompletada() ? "✓" : "○";
			System.out.printf("  %s [ID: %d] %s - Prioridad: %s%n",
					estado,
					tarea.getId(),
					tarea.getDescripcion(),
					tarea.getPrioridad()
			);
		}
	}
}
