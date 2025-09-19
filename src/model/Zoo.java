package model;

import java.util.ArrayList;
import java.util.List;

public class Zoo {
    private String name;
    private String location;
    
    private List<Zone> zones;
    private List<Installation> installations;
    private List<Animal> animals;
    private List<Person> persons;

    public Zoo(String name, String location) {
        this.name = name;
        this.location = location;
        this.zones = new ArrayList<>();
        this.installations = new ArrayList<>();
        this.animals = new ArrayList<>();
        this.persons = new ArrayList<>();
    }

    // Getters and setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<Zone> getZones() {
        return zones;
    }

    public List<Installation> getInstallations() {
        return installations;
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public List<Person> getPersons() {
        return persons;
    }

    // Métodos para agregar elementos

    public void addZone(Zone zone) {
        zones.add(zone);
    }

    public void addInstallation(Installation installation) {
        installations.add(installation);
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public void addPerson(Person person) {
        persons.add(person);
    }
    
    // Métodos de búsqueda - Business logic methods
    
    /**
     * MÉTODO: Buscar animal por ID
     * CONCEPTO: Search method - operación de búsqueda en colección
     * @param id ID del animal a buscar
     * @return Animal encontrado o null si no existe
     */
    public Animal findAnimalById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        
        return animals.stream()
                .filter(animal -> animal.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
