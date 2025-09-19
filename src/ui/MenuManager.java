package ui;

import java.util.Scanner;
import service.ValidationService;
import service.AnimalService;

/**
 * 🖥️ MANEJADOR DE MENÚS: Controla toda la navegación y presentación de menús
 *
 * PRINCIPIOS APLICADOS:
 * - Single Responsibility: Solo maneja UI y navegación
 * - Separation of Concerns: Separa UI de lógica de negocio
 * - User Interface Layer: Capa de presentación
 */
public class MenuManager {

    private ValidationService validationService;
    private AnimalService animalService;
    private Scanner scanner;

    /**
     * 🎯 CONSTRUCTOR: Inyección de dependencias
     * CONCEPTO: Dependency Injection - recibir servicios necesarios
     */
    public MenuManager(ValidationService validationService, AnimalService animalService, Scanner scanner) {
        this.validationService = validationService;
        this.animalService = animalService;
        this.scanner = scanner;
    }

    /**
     * 🎯 MÉTODO: Mostrar menú principal
     * CONCEPTO: UI Display - presentación consistente
     */
    public void showMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🦁 SISTEMA DE GESTIÓN - ZOOLÓGICO SERENGUETI");
        System.out.println("=".repeat(50));
        System.out.println("1. 🦁 Gestión de Animales");
        System.out.println("2. 👥 Gestión de Trabajadores");
        System.out.println("3. 🏢 Gestión de Instalaciones");
        System.out.println("4. 🌟 Zona de Contacto");
        System.out.println("5. 📊 Reportes y Estadísticas");
        System.out.println("6. ❌ Salir");
        System.out.println("=".repeat(50));
    }

    /**
     * 🎯 MÉTODO: Procesar opción del menú principal
     * CONCEPTO: Command Pattern - cada opción ejecuta una acción específica
     */
    public boolean processMainMenuOption(int option) {
        switch (option) {
            case 1:
                handleAnimalManagement();
                break;
            case 2:
                handleWorkerManagement();
                break;
            case 3:
                handleInstallationManagement();
                break;
            case 4:
                handleContactZone();
                break;
            case 5:
                handleReportsAndStatistics();
                break;
            case 6:
                System.out.println("\n👋 ¡Gracias por usar el Sistema de Gestión del Zoológico Serengueti!");
                System.out.println("🦁 ¡Que tengas un excelente día!");
                return false; // Salir del programa
            default:
                System.out.println("❌ Opción no válida. Por favor, seleccione una opción del 1 al 6.");
                break;
        }
        return true; // Continuar ejecutando
    }

    /**
     * 🎯 MÉTODO: Manejar gestión de animales (submenú)
     * CONCEPTO: Submenu navigation - navegación jerárquica
     */
    private void handleAnimalManagement() {
        boolean backToMain = false;

        while (!backToMain) {
            showAnimalMenu();
            int option = validationService.getValidMenuOption(1, 5);
            backToMain = processAnimalMenuOption(option);
        }
    }

    /**
     * 🎯 MÉTODO: Mostrar menú de animales
     * CONCEPTO: Submenu display - menú especializado
     */
    private void showAnimalMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("🦁 GESTIÓN DE ANIMALES");
        System.out.println("=".repeat(40));
        System.out.println("1. ➕ Registrar Nuevo Animal");
        System.out.println("2. 🔍 Buscar Animal por ID");
        System.out.println("3. 📋 Listar Todos los Animales");
        System.out.println("4. 📊 Ver Estadísticas");
        System.out.println("5. ⬅️  Volver al Menú Principal");
        System.out.println("=".repeat(40));
    }

    /**
     * 🎯 MÉTODO: Procesar opciones del menú de animales
     * CONCEPTO: Delegation Pattern - delegar operaciones a servicios especializados
     */
    private boolean processAnimalMenuOption(int option) {
        switch (option) {
            case 1:
                animalService.registerNewAnimal();
                break;
            case 2:
                animalService.searchAnimalById();
                break;
            case 3:
                animalService.listAllAnimals();
                break;
            case 4:
                animalService.showBasicStatistics();
                break;
            case 5:
                System.out.println("⬅️ Volviendo al menú principal...");
                return true; // Volver al menú principal
            default:
                System.out.println("❌ Opción no válida. Por favor, seleccione una opción del 1 al 5.");
                break;
        }

        // Pausa para que el usuario pueda leer la información
        pauseForUser();
        return false; // Continuar en el submenú
    }

    /**
     * 🎯 MÉTODO: Manejar gestión de trabajadores (stub)
     * CONCEPTO: Stub method - placeholder para funcionalidad futura
     */
    private void handleWorkerManagement() {
        System.out.println("\n🚧 FUNCIONALIDAD EN DESARROLLO");
        System.out.println("👥 La gestión de trabajadores estará disponible en una próxima versión.");
        System.out.println("💡 Próximas funciones: Registro de veterinarios, cuidadores, horarios, etc.");
        pauseForUser();
    }

    /**
     * 🎯 MÉTODO: Manejar gestión de instalaciones (stub)
     */
    private void handleInstallationManagement() {
        System.out.println("\n🚧 FUNCIONALIDAD EN DESARROLLO");
        System.out.println("🏢 La gestión de instalaciones estará disponible en una próxima versión.");
        System.out.println("💡 Próximas funciones: Jaulas, hábitats, capacidades, mantenimiento, etc.");
        pauseForUser();
    }

    /**
     * 🎯 MÉTODO: Manejar zona de contacto (stub)
     */
    private void handleContactZone() {
        System.out.println("\n🚧 FUNCIONALIDAD EN DESARROLLO");
        System.out.println("🌟 La zona de contacto estará disponible en una próxima versión.");
        System.out.println("💡 Próximas funciones: Gestión de 60 animales herbívoros, control de visitantes, etc.");
        pauseForUser();
    }

    /**
     * 🎯 MÉTODO: Manejar reportes y estadísticas
     */
    private void handleReportsAndStatistics() {
        System.out.println("\n📊 ===== REPORTES Y ESTADÍSTICAS =====");
        System.out.println("Generando estadísticas del zoológico...\n");

        // Delegar al servicio de animales para estadísticas básicas
        animalService.showBasicStatistics();

        System.out.println("\n🚧 PRÓXIMAS ESTADÍSTICAS:");
        System.out.println("   📈 Reportes de salud por período");
        System.out.println("   💰 Costos de alimentación");
        System.out.println("   👥 Estadísticas de visitantes");
        System.out.println("   📋 Reportes de mantenimiento");

        pauseForUser();
    }

    /**
     * 🎯 MÉTODO: Obtener opción del usuario
     * CONCEPTO: Input handling - manejo centralizado de entrada
     */
    public int getUserChoice() {
        return validationService.getValidMenuOption(1, 6);
    }

    /**
     * 🎯 MÉTODO: Pausa para que el usuario pueda leer
     * CONCEPTO: User experience - mejorar la experiencia del usuario
     */
    private void pauseForUser() {
        System.out.println("\n⏸️  Presione ENTER para continuar...");
        try {
            scanner.nextLine();
        } catch (Exception e) {
            // Ignorar errores de entrada
        }
    }

    /**
     * 🎯 MÉTODO: Mostrar mensaje de bienvenida
     * CONCEPTO: Welcome screen - primera impresión del usuario
     */
    public void showWelcomeMessage() {
        System.out.println("🦁 ================================");
        System.out.println("🦁   ZOOLÓGICO SERENGUETI");
        System.out.println("🦁   Sistema de Gestión v2.0");
        System.out.println("🦁   Arquitectura Refactorizada");
        System.out.println("🦁 ================================\n");
        System.out.println("✅ Sistema inicializado correctamente");
        System.out.println("🏗️  Arquitectura: Clean Code aplicada");
        System.out.println("🔧 Servicios: Validación, Animales, UI separados\n");
    }
}
