package model;

public class Visitor extends Person {
    private String visitDate;
    private boolean contactZoneAccess;

    public Visitor(String id, String name, String address, String phone, String visitDate, boolean contactZoneAccess) {
        super(id, name, address, phone); // Llama al constructor de Person
        this.visitDate = visitDate;
        this.contactZoneAccess = contactZoneAccess;
    }

    // Getters y setters para los atributos propios de Visitor

    public String getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(String visitDate) {
        this.visitDate = visitDate;
    }

    public boolean hasContactZoneAccess() {
        return contactZoneAccess;
    }

    public void setContactZoneAccess(boolean contactZoneAccess) {
        this.contactZoneAccess = contactZoneAccess;
    }
}
