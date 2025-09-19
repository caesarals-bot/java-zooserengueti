package model;

public class Animal {
    private String id;
    private String name;
    private String animalType;    // Mamífero, Ave, Reptil, Pez
    private String family;        // Felino, Proboscídeo, Rapaz, etc.
    private String species;       // León, Tigre, Elefante, etc.
    private int age;
    private String sex;
    private double weight;
    private String healthStatus;
    private String diet;

    public Animal(String id, String name, String animalType, String family, String species, 
                  int age, String sex, double weight, String healthStatus, String diet) {
        this.id = id;
        this.name = name;
        this.animalType = animalType;
        this.family = family;
        this.species = species;
        this.age = age;
        this.sex = sex;
        this.weight = weight;
        this.healthStatus = healthStatus;
        this.diet = diet;
    }

    // Getters and Setters para cada atributo

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAnimalType() {
        return animalType;
    }

    public void setAnimalType(String animalType) {
        this.animalType = animalType;
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public void setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
    }

    public String getDiet() {
        return diet;
    }

    public void setDiet(String diet) {
        this.diet = diet;
    }

    /**
     * MÉTODO: Obtener clasificación completa del animal
     * CONCEPTO: Método de conveniencia para mostrar la taxonomía completa
     */
    public String getFullClassification() {
        return animalType + " → " + family + " → " + species;
    }

    /**
     * MÉTODO: Verificar si el animal puede estar en zona de contacto
     * CONCEPTO: Business logic - reglas de negocio específicas
     */
    public boolean canBeInContactZone() {
        return diet.equals("Herbívoro") && 
               (animalType.equals("Mamífero") || animalType.equals("Ave")) &&
               !family.equals("Felino") && !family.equals("Rapaz");
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %s", name, id, getFullClassification());
    }
}
