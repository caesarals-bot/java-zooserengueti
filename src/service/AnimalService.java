package service;

import java.util.Scanner;
import model.Zoo;
import model.Animal;

/**
 * 🦁 SERVICIO DE ANIMALES: Lógica de negocio específica para gestión de animales
 *
 * PRINCIPIOS APLICADOS:
 * - Single Responsibility: Solo maneja lógica de animales
 * - Business Logic Layer: Separa reglas de negocio de UI
 * - Service Pattern: Encapsula operaciones complejas
 */
public class AnimalService {

    private Zoo zoo;
    private ValidationService validationService;
    private Scanner scanner;

    /**
     * 🎯 CONSTRUCTOR: Inyección de dependencias
     * CONCEPTO: Dependency Injection - recibir todas las dependencias necesarias
     */
    public AnimalService(Zoo zoo, ValidationService validationService, Scanner scanner) {
        this.zoo = zoo;
        this.validationService = validationService;
        this.scanner = scanner;
    }

    /**
     * 🎯 MÉTODO: Registrar nuevo animal completo
     * CONCEPTO: Business operation - operación completa de negocio
     */
    public void registerNewAnimal() {
        System.out.println("\n🦁 ===== REGISTRO DE NUEVO ANIMAL =====");
        System.out.println("Por favor, ingrese los datos del animal:");

        try {
            // 🔹 CONCEPTO: Recolección de datos con validaciones
            String id = validationService.getValidId("\n🔹 ID del Animal (formato XX000): ");

            // Verificar que el ID no exista
            if (zoo.findAnimalById(id) != null) {
                System.out.println("❌ Error: Ya existe un animal con el ID " + id);
                return;
            }

            String name = validationService.getValidName("\n🔹 Nombre del Animal: ");
            String animalType = validationService.getValidAnimalType();
            String family = validationService.getValidFamily();
            String species = validationService.getValidSpecies();
            int age = validationService.getValidAge();
            String sex = validationService.getValidSex();
            double weight = validationService.getValidWeight();
            String healthStatus = validationService.getValidHealthStatus();
            String diet = validationService.getValidDiet();

            // 🔹 CONCEPTO: Creación del objeto con datos validados
            Animal newAnimal = new Animal(id, name, animalType, family, species, age, sex, weight, healthStatus, diet);

            // 🔹 CONCEPTO: Operación de negocio - agregar al zoológico
            zoo.addAnimal(newAnimal);

            // 🔹 CONCEPTO: Feedback al usuario con información adicional
            System.out.println("\n✅ ¡Animal registrado exitosamente!");
            System.out.println("📋 Resumen del animal registrado:");
            System.out.println("   ID: " + newAnimal.getId());
            System.out.println("   Nombre: " + newAnimal.getName());
            System.out.println("   Clasificación: " + newAnimal.getFullClassification());
            System.out.println("   Edad: " + newAnimal.getAge() + " años");
            System.out.println("   Sexo: " + newAnimal.getSex());
            System.out.println("   Peso: " + newAnimal.getWeight() + " kg");
            System.out.println("   Salud: " + newAnimal.getHealthStatus());
            System.out.println("   Dieta: " + newAnimal.getDiet());

            // 🔹 CONCEPTO: Business rule - verificar elegibilidad para zona de contacto
            if (newAnimal.canBeInContactZone()) {
                System.out.println("🌟 Este animal ES ELEGIBLE para la zona de contacto con visitantes.");
            } else {
                System.out.println("⚠️  Este animal NO es elegible para la zona de contacto.");
            }

        } catch (Exception e) {
            System.out.println("❌ Error inesperado durante el registro: " + e.getMessage());
            System.out.println("Por favor, intente nuevamente.");
        }
    }

    /**
     * 🎯 MÉTODO: Buscar animal por ID
     * CONCEPTO: Search operation con feedback detallado
     */
    public void searchAnimalById() {
        System.out.println("\n🔍 ===== BÚSQUEDA DE ANIMAL POR ID =====");

        if (zoo.getAnimals().isEmpty()) {
            System.out.println("📋 No hay animales registrados en el zoológico.");
            return;
        }

        String searchId = validationService.getValidId("Ingrese el ID del animal a buscar: ");
        Animal foundAnimal = zoo.findAnimalById(searchId);

        if (foundAnimal != null) {
            System.out.println("\n✅ ¡Animal encontrado!");
            displayAnimalDetails(foundAnimal);
        } else {
            System.out.println("\n❌ No se encontró ningún animal con el ID: " + searchId);
            System.out.println("💡 Sugerencia: Verifique que el ID esté escrito correctamente.");
        }
    }

    /**
     * 🎯 MÉTODO: Listar todos los animales
     * CONCEPTO: List operation con formato profesional
     */
    public void listAllAnimals() {
        System.out.println("\n📋 ===== LISTA DE TODOS LOS ANIMALES =====");

        if (zoo.getAnimals().isEmpty()) {
            System.out.println("📋 No hay animales registrados en el zoológico.");
            System.out.println("💡 Sugerencia: Registre algunos animales primero usando la opción de registro.");
            return;
        }

        System.out.println("Total de animales registrados: " + zoo.getAnimals().size());
        System.out.println("\n" + "=".repeat(80));

        for (int i = 0; i < zoo.getAnimals().size(); i++) {
            Animal animal = zoo.getAnimals().get(i);
            System.out.println("🦁 ANIMAL #" + (i + 1));
            displayAnimalSummary(animal);
            System.out.println("-".repeat(80));
        }
    }

    /**
     * 🎯 MÉTODO: Mostrar detalles completos de un animal
     * CONCEPTO: Display helper method - formateo consistente
     */
    private void displayAnimalDetails(Animal animal) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🦁 DETALLES COMPLETOS DEL ANIMAL");
        System.out.println("=".repeat(50));
        System.out.println("ID: " + animal.getId());
        System.out.println("Nombre: " + animal.getName());
        System.out.println("Clasificación Taxonómica: " + animal.getFullClassification());
        System.out.println("Edad: " + animal.getAge() + " años");
        System.out.println("Sexo: " + animal.getSex());
        System.out.println("Peso: " + animal.getWeight() + " kg");
        System.out.println("Estado de Salud: " + animal.getHealthStatus());
        System.out.println("Dieta: " + animal.getDiet());
        System.out.println("Zona de Contacto: " + (animal.canBeInContactZone() ? "✅ Elegible" : "❌ No elegible"));
        System.out.println("=".repeat(50));
    }

    /**
     * 🎯 MÉTODO: Mostrar resumen de un animal
     * CONCEPTO: Summary display - información condensada
     */
    private void displayAnimalSummary(Animal animal) {
        System.out.println("   ID: " + animal.getId() + " | Nombre: " + animal.getName());
        System.out.println("   Especie: " + animal.getSpecies() + " | Edad: " + animal.getAge() + " años");
        System.out.println("   Dieta: " + animal.getDiet() + " | Salud: " + animal.getHealthStatus());
        System.out.println("   Zona Contacto: " + (animal.canBeInContactZone() ? "✅ Sí" : "❌ No"));
    }

    /**
     * 🎯 MÉTODO: Verificar si un ID ya existe
     * CONCEPTO: Business validation - verificar reglas de negocio
     */
    public boolean isIdAlreadyExists(String id) {
        return zoo.findAnimalById(id) != null;
    }

    /**
     * 🎯 MÉTODO: Obtener estadísticas básicas de animales
     * CONCEPTO: Data aggregation - procesamiento de datos
     */
    public void showBasicStatistics() {
        System.out.println("\n📊 ===== ESTADÍSTICAS BÁSICAS =====");

        if (zoo.getAnimals().isEmpty()) {
            System.out.println("📋 No hay datos para mostrar estadísticas.");
            return;
        }

        int totalAnimals = zoo.getAnimals().size();
        System.out.println("🦁 Total de animales: " + totalAnimals);

        // Contar por tipo de animal
        long mammals = zoo.getAnimals().stream().filter(a -> a.getAnimalType().equals("Mamífero")).count();
        long birds = zoo.getAnimals().stream().filter(a -> a.getAnimalType().equals("Ave")).count();
        long reptiles = zoo.getAnimals().stream().filter(a -> a.getAnimalType().equals("Reptil")).count();
        long amphibians = zoo.getAnimals().stream().filter(a -> a.getAnimalType().equals("Anfibio")).count();
        long fish = zoo.getAnimals().stream().filter(a -> a.getAnimalType().equals("Peces")).count();

        System.out.println("\n📊 Por tipo de animal:");
        System.out.println("   🦁 Mamíferos: " + mammals);
        System.out.println("   🦅 Aves: " + birds);
        System.out.println("   🦎 Reptiles: " + reptiles);
        System.out.println("   🐸 Anfibios: " + amphibians);
        System.out.println("   🐟 Peces: " + fish);

        // Contar por dieta
        long herbivores = zoo.getAnimals().stream().filter(a -> a.getDiet().equals("Herbívoro")).count();
        long carnivores = zoo.getAnimals().stream().filter(a -> a.getDiet().equals("Carnívoro")).count();
        long omnivores = zoo.getAnimals().stream().filter(a -> a.getDiet().equals("Omnívoro")).count();

        System.out.println("\n🍃 Por tipo de dieta:");
        System.out.println("   🌱 Herbívoros: " + herbivores);
        System.out.println("   🥩 Carnívoros: " + carnivores);
        System.out.println("   🍽️  Omnívoros: " + omnivores);

        // Animales elegibles para zona de contacto
        long contactZoneEligible = zoo.getAnimals().stream().filter(Animal::canBeInContactZone).count();
        System.out.println("\n🌟 Elegibles para zona de contacto: " + contactZoneEligible + " de " + totalAnimals);
    }
}
