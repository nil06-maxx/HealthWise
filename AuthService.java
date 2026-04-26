package service;

import model.*;
import repository.UserRepository;

public class AuthService {

    private UserRepository userRepo;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User login(String username, String password) {

        for (User u : userRepo.getAllUsers()) {

            if (u.getUsername() != null &&
                u.getPassword() != null &&
                u.getUsername().equals(username) &&
                u.getPassword().equals(password)) {

                return u;
            }
        }

        return null;
    }
}