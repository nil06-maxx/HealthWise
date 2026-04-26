package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import service.*;

public class PatientListFrame extends JFrame {

    public PatientListFrame(UserService userService) {

        setTitle("Patients List");
        setSize(600, 400);
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Name", "Age", "Disease"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        var patients = userService.getAllPatients();

        for (var p : patients) {
            model.addRow(new Object[]{
                    p.getId(),
                    p.getName(),
                    p.getAge(),
                    p.getDisease()
            });
        }

        add(scrollPane, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}