package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import service.*;

public class AppointmentListFrame extends JFrame {

    public AppointmentListFrame(AppointmentService appointmentService) {

        setTitle("Appointments List");
        setSize(700, 400);
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Patient ID", "Doctor ID", "Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        var list = appointmentService.getAllAppointments();

        for (var a : list) {
            model.addRow(new Object[]{
                    a.getId(),
                    a.getPatientId(),
                    a.getDoctorId(),
                    a.getDate(),
                    a.getStatus()
            });
        }

        add(scrollPane, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}