package repository;

import model.Bill;
import util.DBConnection;

import java.sql.*;
import java.util.*;

public class BillRepository {

    public void addBill(Bill bill) {
        String sql = "INSERT INTO bills (patient_id, amount, description) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bill.getPatientId());
            ps.setDouble(2, bill.getAmount());
            ps.setString(3, bill.getDescription());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Bill> getAll() {
        List<Bill> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM bills")) {

            while (rs.next()) {
                list.add(new Bill(
                        rs.getInt("id"),
                        rs.getInt("patient_id"),
                        rs.getDouble("amount"),
                        rs.getString("description")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Bill> getByPatientId(int pid) {
        List<Bill> list = new ArrayList<>();
        for (Bill b : getAll()) {
            if (b.getPatientId() == pid) list.add(b);
        }
        return list;
    }
}