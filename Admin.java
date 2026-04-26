package model;

public class Admin extends User {

    public Admin(int id, String name, String username, String password) {
        super(id, name, Role.ADMIN, username, password);
    }

    public void display() {
        System.out.println("Admin ID: " + id +
                ", Name: " + name +
                ", Username: " + username);
    }
}