package model;

import java.util.ArrayList;
import java.util.List;

public class Installation {
    private int code;
    private String description;
    private Zone zone; // Zona a la que pertenece esta instalación
    private int maxCapacity;
    private int yearInstalled;
    private List<Animal> animals;

    public Installation(int code, String description, Zone zone, int maxCapacity, int yearInstalled) {
        this.code = code;
        this.description = description;
        this.zone = zone;
        this.maxCapacity = maxCapacity;
        this.yearInstalled = yearInstalled;
        this.animals = new ArrayList<>();
    }

    // Getters y setters

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Zone getZone() {
        return zone;
    }

    public void setZone(Zone zone) {
        this.zone = zone;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public int getYearInstalled() {
        return yearInstalled;
    }

    public void setYearInstalled(int yearInstalled) {
        this.yearInstalled = yearInstalled;
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    // Método para agregar animal, verifica que no se exceda la capacidad

    public boolean addAnimal(Animal animal) {
        if (animals.size() < maxCapacity) {
            animals.add(animal);
            return true;
        } else {
            System.out.println("Installation capacity reached.");
            return false;
        }
    }
}
