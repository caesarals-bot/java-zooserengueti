package model;

public class Worker extends Person {
    private String position;
    private double salary;
    private String hireDate;

    public Worker(String id, String name, String address, String phone,
                  String position, double salary, String hireDate) {
        super(id, name, address, phone); // Llama al constructor de Person
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Getters y setters para los atributos propios de Worker

    public String getPosition() {
        return position;
    }
    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getHireDate() {
        return hireDate;
    }
    public void setHireDate(String hireDate) {
        this.hireDate = hireDate;
    }
}
