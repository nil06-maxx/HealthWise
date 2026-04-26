package model;

public class Doctor extends User {

    private String specialization;

    public Doctor(int id, String name, String specialization,
                  String username, String password) {

        super(id, name, Role.DOCTOR, username, password);
        this.specialization = specialization;
    }

    public String getSpecialization() { return specialization; }

    @Override
    public void display() {
        System.out.println("Doctor ID: " + id +
                ", Name: " + name +
                ", Specialization: " + specialization +
                ", Username: " + username);
    }
}