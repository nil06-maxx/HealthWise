package model;

public class Patient extends User {

    private int age;
    private String disease;

    public Patient(int id, String name, int age, String disease) {
        super(id, name, Role.PATIENT, "", "");
        this.age = age;
        this.disease = disease;
    }

    public int getAge() { return age; }
    public String getDisease() { return disease; }

    @Override
    public void display() {
        System.out.println("Patient ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Disease: " + disease);
    }
}