package main;

import java.util.Scanner;
import model.Zoo;
import service.ValidationService;
import service.AnimalService;
import ui.MenuManager;

/**
 * 🦁 APLICACIÓN PRINCIPAL: Coordinador del sistema con Clean Architecture
 * 
 * PRINCIPIOS APLICADOS:
 * - Single Responsibility: Solo coordina servicios y maneja ciclo de vida
 * - Dependency Injection: Inyecta dependencias a los servicios
 * - Clean Architecture: Separación clara de capas
 * - Main Class Pattern: Punto de entrada simple y limpio
 * 
 * ARQUITECTURA:
 * ZooApp (Main) → MenuManager (UI) → Services (Business Logic) → Models (Data)
 */
public class ZooApp {
    
    // 🔹 CONCEPTO: Dependencias principales del sistema
    private static Zoo zoo;
    private static Scanner scanner;
    private static ValidationService validationService;
    private static AnimalService animalService;
    private static MenuManager menuManager;

    /**
     * 🎯 MÉTODO PRINCIPAL: Punto de entrada del sistema
     * CONCEPTO: Main method - coordinación de alto nivel
     */
    public static void main(String[] args) {
        try {
            // 🔹 PASO 1: Inicializar sistema y dependencias
            initializeSystem();
            
            // 🔹 PASO 2: Ejecutar bucle principal de la aplicación
            runMainLoop();
            
        } catch (Exception e) {
            System.err.println("❌ Error crítico en el sistema: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // 🔹 PASO 3: Limpiar recursos al terminar
            cleanup();
        }
    }
    
    /**
     * 🎯 MÉTODO: Inicializar sistema con Dependency Injection
     * CONCEPTO: System initialization - configurar todas las dependencias
     */
    private static void initializeSystem() {
        // 🔹 CONCEPTO: Crear dependencias base
        zoo = new Zoo("Zoológico Serengueti", "Reserva Natural Serengueti");
        scanner = new Scanner(System.in);
        
        // 🔹 CONCEPTO: Dependency Injection - inyectar dependencias a servicios
        validationService = new ValidationService(scanner);
        animalService = new AnimalService(zoo, validationService, scanner);
        menuManager = new MenuManager(validationService, animalService, scanner);
        
        // 🔹 CONCEPTO: Welcome message - primera impresión del usuario
        menuManager.showWelcomeMessage();
    }
    
    /**
     * 🎯 MÉTODO: Bucle principal de la aplicación
     * CONCEPTO: Main application loop - delegación a UI manager
     */
    private static void runMainLoop() {
        boolean continueRunning = true;
        
        while (continueRunning) {
            // 🔹 CONCEPTO: Delegation Pattern - delegar a especialistas
            menuManager.showMainMenu();
            int option = menuManager.getUserChoice();
            continueRunning = menuManager.processMainMenuOption(option);
        }
    }
    
    /**
     * 🎯 MÉTODO: Limpiar recursos del sistema
     * CONCEPTO: Resource cleanup - buenas prácticas de programación
     */
    private static void cleanup() {
        if (scanner != null) {
            scanner.close();
        }
        System.out.println("\n🧹 Recursos del sistema liberados correctamente.");
        System.out.println("👋 ¡Sistema cerrado exitosamente!");
    }
}
