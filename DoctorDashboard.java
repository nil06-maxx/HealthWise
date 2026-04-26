package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.*;
import service.*;

public class DoctorDashboard extends JFrame {

    private Doctor doctor;
    private AppointmentService appointmentService;
    private DefaultTableModel model;

    public DoctorDashboard(Doctor doctor,
                           AppointmentService appointmentService) {

        this.doctor = doctor;
        this.appointmentService = appointmentService;

        setTitle("Doctor Dashboard - " + doctor.getName());
        setSize(700, 400);
        setLayout(new BorderLayout());

        // ===== Table Setup =====
        String[] columns = {"ID", "Patient ID", "Date", "Status", "Prescription"};
        model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // ===== Buttons Panel =====
        JPanel panel = new JPanel();

        JButton refreshBtn = new JButton("Refresh");
        JButton prescribeBtn = new JButton("Add Prescription");
        JButton completeBtn = new JButton("Mark Completed");
        JButton logoutBtn = new JButton("Logout");

        panel.add(refreshBtn);
        panel.add(prescribeBtn);
        panel.add(completeBtn);
        panel.add(logoutBtn);

        add(panel, BorderLayout.SOUTH);

        // ===== Load Data Initially =====
        loadAppointments();

        // ===== Refresh =====
        refreshBtn.addActionListener(e -> loadAppointments());

        // ===== Add Prescription =====
        prescribeBtn.addActionListener(e -> {
            try {
                int row = table.getSelectedRow();

                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Select an appointment first");
                    return;
                }

                int appointmentId = (int) model.getValueAt(row, 0);

                String prescription = JOptionPane.showInputDialog("Enter Prescription:");

                appointmentService.addPrescription(
                        appointmentId,
                        doctor.getId(),
                        prescription
                );

                JOptionPane.showMessageDialog(this, "Prescription added!");
                loadAppointments();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // ===== Mark Completed =====
        completeBtn.addActionListener(e -> {
            try {
                int row = table.getSelectedRow();

                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Select an appointment first");
                    return;
                }

                int appointmentId = (int) model.getValueAt(row, 0);

                appointmentService.markCompleted(
                        appointmentId,
                        doctor.getId()
                );

                JOptionPane.showMessageDialog(this, "Marked as completed!");
                loadAppointments();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // ===== Logout (FIXED) =====
        logoutBtn.addActionListener(e -> {
            dispose();
            JOptionPane.showMessageDialog(null, "Logged out");
            // NOTE: LoginFrame reopening handled from higher flow if needed
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ===== Load Appointments into Table =====
    private void loadAppointments() {
        model.setRowCount(0);

        for (Appointment a :
                appointmentService.getAppointmentsByDoctor(doctor.getId())) {

            model.addRow(new Object[]{
                    a.getId(),
                    a.getPatientId(),
                    a.getDate(),
                    a.getStatus(),
                    a.getPrescription().isEmpty() ? "N/A" : a.getPrescription()
            });
        }
    }
}