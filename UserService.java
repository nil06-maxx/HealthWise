package service;

import model.*;
import repository.UserRepository;

import java.util.List;

public class UserService {

    private UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public void signupAdmin(String name, String username, String password) {
        userRepo.addUser(new Admin(0, name, username, password));
    }

    public void signupDoctor(String name, String spec, String username, String password) {
        if (userRepo.usernameExists(username)) {
            throw new RuntimeException("Username exists");
        }
        userRepo.addUser(new Doctor(0, name, spec, username, password));
    }

    public void addPatient(String name, int age, String disease) {
        userRepo.addUser(new Patient(0, name, age, disease));
    }

    public List<Doctor> getAllDoctors() {
        return userRepo.getAllDoctors();
    }

    public List<Patient> getAllPatients() {
        return userRepo.getAllPatients();
    }

    public User getUserById(int id) {
        return userRepo.getUserById(id);
    }
}