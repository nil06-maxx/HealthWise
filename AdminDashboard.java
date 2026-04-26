package ui;

import javax.swing.*;
import java.awt.*;

import service.*;
import repository.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard(UserService userService,
                          AppointmentService appointmentService,
                          BillingService billingService,
                          UserRepository userRepo,
                          AppointmentRepository appointmentRepo,
                          BillRepository billRepo) {

        setTitle("Admin Dashboard");
        setSize(500, 500);
        setLayout(new GridLayout(8, 1, 10, 10));

        JButton addDoctorBtn = new JButton("Add Doctor");
        JButton addPatientBtn = new JButton("Add Patient");
        JButton bookAppointmentBtn = new JButton("Book Appointment");
        JButton generateBillBtn = new JButton("Generate Bill");

        JButton viewDoctorsBtn = new JButton("View Doctors");
        JButton viewPatientsBtn = new JButton("View Patients");
        JButton viewAppointmentsBtn = new JButton("View Appointments");

        JButton logoutBtn = new JButton("Logout");

        add(addDoctorBtn);
        add(addPatientBtn);
        add(bookAppointmentBtn);
        add(generateBillBtn);
        add(viewDoctorsBtn);
        add(viewPatientsBtn);
        add(viewAppointmentsBtn);
        add(logoutBtn);

        // ===== Add Doctor =====
        addDoctorBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog("Name:");
            String spec = JOptionPane.showInputDialog("Specialization:");
            String user = JOptionPane.showInputDialog("Username:");
            String pass = JOptionPane.showInputDialog("Password:");

            if (name == null || spec == null || user == null || pass == null ||
                name.isEmpty() || spec.isEmpty() || user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields required");
                return;
            }

            userService.signupDoctor(name, spec, user, pass);
            JOptionPane.showMessageDialog(this, "Doctor added");
        });

        // ===== Add Patient =====
        addPatientBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog("Name:");
            String ageStr = JOptionPane.showInputDialog("Age:");
            String disease = JOptionPane.showInputDialog("Disease:");

            try {
                int age = Integer.parseInt(ageStr);
                userService.addPatient(name, age, disease);
                JOptionPane.showMessageDialog(this, "Patient added");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        });

        // ===== Book Appointment =====
        bookAppointmentBtn.addActionListener(e -> {
            try {
                int pid = Integer.parseInt(JOptionPane.showInputDialog("Patient ID:"));
                int did = Integer.parseInt(JOptionPane.showInputDialog("Doctor ID:"));
                String date = JOptionPane.showInputDialog("Date:");

                appointmentService.bookAppointment(pid, did, date);
                JOptionPane.showMessageDialog(this, "Appointment booked");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error");
            }
        });

        // ===== Generate Bill =====
        generateBillBtn.addActionListener(e -> {
            try {
                int pid = Integer.parseInt(JOptionPane.showInputDialog("Patient ID:"));
                double amount = Double.parseDouble(JOptionPane.showInputDialog("Amount:"));
                String desc = JOptionPane.showInputDialog("Description:");

                billingService.generateBill(pid, amount, desc);
                JOptionPane.showMessageDialog(this, "Bill generated");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error");
            }
        });

        // ===== Views =====
        viewDoctorsBtn.addActionListener(e -> new DoctorListFrame(userService));
        viewPatientsBtn.addActionListener(e -> new PatientListFrame(userService));
        viewAppointmentsBtn.addActionListener(e -> new AppointmentListFrame(appointmentService));

        // ===== Logout =====
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame(userService, appointmentService, billingService,
                    new AuthService(userRepo),
                    userRepo, appointmentRepo, billRepo);
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}