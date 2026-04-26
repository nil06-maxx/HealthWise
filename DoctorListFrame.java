package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import service.*;

public class DoctorListFrame extends JFrame {

    public DoctorListFrame(UserService userService) {

        setTitle("Doctors List");
        setSize(600, 400);
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Name", "Specialization"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        var doctors = userService.getAllDoctors();

        for (var d : doctors) {
            model.addRow(new Object[]{
                    d.getId(),
                    d.getName(),
                    d.getSpecialization()
            });
        }

        add(scrollPane, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}