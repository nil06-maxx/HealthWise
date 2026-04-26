package repository;

import model.*;
import util.DBConnection;

import java.sql.*;
import java.util.*;

public class UserRepository {

    public void addUser(User user) {
        String sql = "INSERT INTO users (name, role, username, password, age, disease, specialization) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getRole().toString());
            ps.setString(3, user.getUsername());
            ps.setString(4, user.getPassword());

            if (user instanceof Patient p) {
                ps.setInt(5, p.getAge());
                ps.setString(6, p.getDisease());
                ps.setNull(7, Types.VARCHAR);
            } else if (user instanceof Doctor d) {
                ps.setNull(5, Types.INTEGER);
                ps.setNull(6, Types.VARCHAR);
                ps.setString(7, d.getSpecialization());
            } else {
                ps.setNull(5, Types.INTEGER);
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.VARCHAR);
            }

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return map(rs);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean usernameExists(String username) {
        return findByUsername(username) != null;
    }

    public User getUserById(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return map(rs);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {

            while (rs.next()) list.add(map(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Doctor> getAllDoctors() {
        List<Doctor> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM users WHERE role='DOCTOR'")) {

            while (rs.next()) list.add((Doctor) map(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Patient> getAllPatients() {
        List<Patient> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM users WHERE role='PATIENT'")) {

            while (rs.next()) list.add((Patient) map(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    private User map(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        Role role = Role.valueOf(rs.getString("role"));
        String username = rs.getString("username");
        String password = rs.getString("password");

        return switch (role) {
            case ADMIN -> new Admin(id, name, username, password);
            case DOCTOR -> new Doctor(id, name, rs.getString("specialization"), username, password);
            case PATIENT -> new Patient(id, name, rs.getInt("age"), rs.getString("disease"));
        };
    }
}