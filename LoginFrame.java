package ui;

import javax.swing.*;
import java.awt.*;

import model.*;
import service.*;
import repository.*;

public class LoginFrame extends JFrame {

    public LoginFrame(UserService userService,
                      AppointmentService appointmentService,
                      BillingService billingService,
                      AuthService authService,
                      UserRepository userRepo,
                      AppointmentRepository appointmentRepo,
                      BillRepository billRepo) {

        setTitle("Hospital Management System - Login");
        setSize(400, 250);
        setLayout(new GridLayout(4, 2, 10, 10));

        JLabel userLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton exitBtn = new JButton("Exit");

        add(userLabel);
        add(usernameField);
        add(passLabel);
        add(passwordField);
        add(new JLabel(""));
        add(new JLabel(""));
        add(loginBtn);
        add(exitBtn);

        loginBtn.addActionListener(e -> {

            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter username and password");
                return;
            }

            User user = authService.login(username, password);

            if (user == null) {
                JOptionPane.showMessageDialog(this,
                        "Invalid username or password");
                return;
            }

            dispose();

            if (user.getRole() == Role.ADMIN) {

                new AdminDashboard(
                        userService,
                        appointmentService,
                        billingService,
                        userRepo,
                        appointmentRepo,
                        billRepo
                );

            } else if (user.getRole() == Role.DOCTOR) {

                new DoctorDashboard(
                        (Doctor) user,
                        appointmentService
                );

            } else {
                JOptionPane.showMessageDialog(null,
                        "Patients cannot log in");
            }
        });

        exitBtn.addActionListener(e -> System.exit(0));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}