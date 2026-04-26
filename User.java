package model;

public abstract class User {

    protected int id;
    protected String name;
    protected Role role;
    protected String username;
    protected String password;

    public User(int id, String name, Role role, String username, String password) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.username = username;
        this.password = password;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Role getRole() { return role; }

    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public void setId(int id) { this.id = id; }

    public abstract void display();
}