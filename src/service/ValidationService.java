package service;

import java.util.Scanner;
import java.util.Arrays;
import java.util.List;
import util.StringUtils;

/**
 * 🔐 SERVICIO DE VALIDACIONES: Centraliza toda la lógica de validación
 *
 * PRINCIPIOS APLICADOS:
 * - Single Responsibility: Solo se encarga de validaciones
 * - DRY: Evita duplicación de código de validación
 * - Separation of Concerns: Separa validación de lógica de negocio
 */
public class ValidationService {

    private Scanner scanner;

    // 🔹 CONCEPTO: Listas de valores válidos - fácil de mantener y extender
    private static final List<String> VALID_ANIMAL_TYPES = Arrays.asList(
        "Mamífero", "Ave", "Reptil", "Anfibio", "Peces"
    );

    private static final List<String> VALID_FAMILIES = Arrays.asList(
        "Felidae", "Canidae", "Ursidae", "Elephantidae", "Primates",
        "Accipitridae", "Psittacidae", "Columbidae", "Anatidae",
        "Viperidae", "Gekkonidae", "Iguanidae", "Boidae",
        "Ranidae", "Salamandridae", "Bufonidae",
        "Cyprinidae", "Cichlidae", "Poeciliidae"
    );

    private static final List<String> VALID_SEXES = Arrays.asList("Macho", "Hembra");
    private static final List<String> VALID_HEALTH_STATUS = Arrays.asList(
        "Excelente", "Bueno", "Regular", "Malo", "Crítico"
    );
    private static final List<String> VALID_DIETS = Arrays.asList(
        "Herbívoro", "Carnívoro", "Omnívoro"
    );

    /**
     * 🎯 CONSTRUCTOR: Inyección de dependencias básica
     * CONCEPTO: Dependency Injection - recibir dependencias desde afuera
     */
    public ValidationService(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * 🎯 MÉTODO: Obtener ID válido con validaciones
     * CONCEPTO: Input validation con retry pattern
     */
    public String getValidId(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = StringUtils.cleanInput(scanner.nextLine());

            if (!StringUtils.isNotEmpty(input)) {
                System.out.println("❌ Error: El ID no puede estar vacío.");
                continue;
            }

            if (!input.matches("^[A-Z]{2}\\d{3}$")) {
                System.out.println("❌ Error: El ID debe tener formato XX000 (2 letras mayúsculas + 3 números).");
                System.out.println("   Ejemplo: AN001, MA002, etc.");
                continue;
            }

            return input;
        }
    }

    /**
     * 🎯 MÉTODO: Obtener nombre válido
     * CONCEPTO: String validation con formatting automático
     */
    public String getValidName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = StringUtils.cleanInput(scanner.nextLine());

            if (!StringUtils.isNotEmpty(input)) {
                System.out.println("❌ Error: El nombre no puede estar vacío.");
                continue;
            }

            if (input.length() < 2) {
                System.out.println("❌ Error: El nombre debe tener al menos 2 caracteres.");
                continue;
            }

            return StringUtils.capitalizeFirstLetter(input);
        }
    }

    /**
     * 🎯 MÉTODO: Obtener opción válida de una lista
     * CONCEPTO: Generic validation method - reutilizable para cualquier lista
     */
    public String getValidOption(String prompt, List<String> validOptions, String fieldName) {
        while (true) {
            System.out.println(prompt);
            System.out.println("Opciones válidas:");
            for (int i = 0; i < validOptions.size(); i++) {
                System.out.println((i + 1) + ". " + validOptions.get(i));
            }
            System.out.print("Seleccione una opción (1-" + validOptions.size() + "): ");

            String input = StringUtils.cleanInput(scanner.nextLine());

            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= validOptions.size()) {
                    return validOptions.get(choice - 1);
                } else {
                    System.out.println("❌ Error: Seleccione un número entre 1 y " + validOptions.size());
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Ingrese un número válido.");
            }
        }
    }

    /**
     * 🎯 MÉTODO: Obtener tipo de animal válido
     */
    public String getValidAnimalType() {
        return getValidOption(
            "\n🔹 Tipo de Animal:",
            VALID_ANIMAL_TYPES,
            "tipo de animal"
        );
    }

    /**
     * 🎯 MÉTODO: Obtener familia válida
     */
    public String getValidFamily() {
        return getValidOption(
            "\n🔹 Familia:",
            VALID_FAMILIES,
            "familia"
        );
    }

    /**
     * 🎯 MÉTODO: Obtener sexo válido
     */
    public String getValidSex() {
        return getValidOption(
            "\n🔹 Sexo:",
            VALID_SEXES,
            "sexo"
        );
    }

    /**
     * 🎯 MÉTODO: Obtener estado de salud válido
     */
    public String getValidHealthStatus() {
        return getValidOption(
            "\n🔹 Estado de Salud:",
            VALID_HEALTH_STATUS,
            "estado de salud"
        );
    }

    /**
     * 🎯 MÉTODO: Obtener dieta válida
     */
    public String getValidDiet() {
        return getValidOption(
            "\n🔹 Dieta:",
            VALID_DIETS,
            "dieta"
        );
    }

    /**
     * 🎯 MÉTODO: Obtener edad válida
     * CONCEPTO: Numeric validation con rangos
     */
    public int getValidAge() {
        while (true) {
            System.out.print("\n🔹 Edad (en años): ");
            String input = StringUtils.cleanInput(scanner.nextLine());

            try {
                int age = Integer.parseInt(input);
                if (age < 0) {
                    System.out.println("❌ Error: La edad no puede ser negativa.");
                    continue;
                }
                if (age > 100) {
                    System.out.println("❌ Error: La edad parece demasiado alta (máximo 100 años).");
                    continue;
                }
                return age;
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Ingrese un número válido.");
            }
        }
    }

    /**
     * 🎯 MÉTODO: Obtener peso válido
     * CONCEPTO: Decimal validation con rangos realistas
     */
    public double getValidWeight() {
        while (true) {
            System.out.print("\n🔹 Peso (en kg): ");
            String input = StringUtils.cleanInput(scanner.nextLine());

            try {
                double weight = Double.parseDouble(input);
                if (weight <= 0) {
                    System.out.println("❌ Error: El peso debe ser mayor a 0.");
                    continue;
                }
                if (weight > 10000) {
                    System.out.println("❌ Error: El peso parece demasiado alto (máximo 10,000 kg).");
                    continue;
                }
                return weight;
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Ingrese un número válido (puede usar decimales, ej: 25.5).");
            }
        }
    }

    /**
     * 🎯 MÉTODO: Obtener especie como texto libre
     * CONCEPTO: Free text validation con formatting
     */
    public String getValidSpecies() {
        while (true) {
            System.out.print("\n🔹 Especie (ej: León, Tigre, Elefante): ");
            String input = StringUtils.cleanInput(scanner.nextLine());

            if (!StringUtils.isNotEmpty(input)) {
                System.out.println("❌ Error: La especie no puede estar vacía.");
                continue;
            }

            if (input.length() < 2) {
                System.out.println("❌ Error: La especie debe tener al menos 2 caracteres.");
                continue;
            }

            return StringUtils.capitalizeFirstLetter(input);
        }
    }

    /**
     * 🎯 MÉTODO: Obtener opción de menú válida
     * CONCEPTO: Menu validation - reutilizable para cualquier menú
     */
    public int getValidMenuOption(int minOption, int maxOption) {
        while (true) {
            System.out.print("Seleccione una opción (" + minOption + "-" + maxOption + "): ");
            String input = StringUtils.cleanInput(scanner.nextLine());

            try {
                int option = Integer.parseInt(input);
                if (option >= minOption && option <= maxOption) {
                    return option;
                } else {
                    System.out.println("❌ Error: Seleccione un número entre " + minOption + " y " + maxOption);
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Ingrese un número válido.");
            }
        }
    }
}
