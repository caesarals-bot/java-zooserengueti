package model;

import java.util.ArrayList;
import java.util.List;

public class Zone {
    private String code;
    private String name;
    private double size; // en metros cuadrados, por ejemplo
    private String type; // tipo de zona (por ejemplo, "Felinos", "Acuática", etc.)
    private List<Installation> installations;

    public Zone(String code, String name, double size, String type) {
        this.code = code;
        this.name = name;
        this.size = size;
        this.type = type;
        this.installations = new ArrayList<>();
    }

    // Getters y setters

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Installation> getInstallations() {
        return installations;
    }

    // Método para agregar una instalación a la zona

    public void addInstallation(Installation installation) {
        installations.add(installation);
    }
}
