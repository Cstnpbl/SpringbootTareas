package com.utn.tareas.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class MensajeService {

    @Value("${app.nombre}")
    private String nombreApp;

    @Value("${spring.profiles.active:default}")
    private String perfilActivo;

    /**
     * Muestra un mensaje de bienvenida
     */
    public void mostrarBienvenida() {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║                                                ║");
        System.out.println("║          ¡BIENVENIDO A " + nombreApp.toUpperCase() + "!        ║");
        System.out.println("║                                                ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println("Perfil activo: " + perfilActivo.toUpperCase());
        System.out.println();
    }

    /**
     * Muestra un mensaje de despedida
     */
    public void mostrarDespedida() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║                                                ║");
        System.out.println("║         ¡GRACIAS POR USAR " + nombreApp.toUpperCase() + "!       ║");
        System.out.println("║              ¡Hasta pronto!                    ║");
        System.out.println("║                                                ║");
        System.out.println("╚════════════════════════════════════════════════╝");
    }

    /**
     * Muestra un separador visual
     */
    public void mostrarSeparador() {
        System.out.println("\n" + "═".repeat(50) + "\n");
    }

    /**
     * Muestra un título de sección
     */
    public void mostrarTituloSeccion(String titulo) {
        System.out.println("\n▶ " + titulo.toUpperCase());
        System.out.println("─".repeat(50));
    }
}

