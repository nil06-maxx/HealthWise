package repository;

import model.*;
import util.DBConnection;

import java.sql.*;
import java.util.*;

public class AppointmentRepository {

    public void addAppointment(Appointment a) {
        String sql = "INSERT INTO appointments (patient_id, doctor_id, date, status, prescription) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setString(3, a.getDate());
            ps.setString(4, a.getStatus().toString());
            ps.setString(5, a.getPrescription());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Appointment> getAll() {
        List<Appointment> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM appointments")) {

            while (rs.next()) {
                list.add(new Appointment(
                        rs.getInt("id"),
                        rs.getInt("patient_id"),
                        rs.getInt("doctor_id"),
                        rs.getString("date"),
                        AppointmentStatus.valueOf(rs.getString("status")),
                        rs.getString("prescription")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Appointment getById(int id) {
        return getAll().stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Appointment> getByDoctorId(int doctorId) {
        List<Appointment> list = new ArrayList<>();
        for (Appointment a : getAll()) {
            if (a.getDoctorId() == doctorId) list.add(a);
        }
        return list;
    }

    public List<Appointment> getByPatientId(int patientId) {
        List<Appointment> list = new ArrayList<>();
        for (Appointment a : getAll()) {
            if (a.getPatientId() == patientId) list.add(a);
        }
        return list;
    }

    public void update(Appointment a) {
        String sql = "UPDATE appointments SET status=?, prescription=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, a.getStatus().toString());
            ps.setString(2, a.getPrescription());
            ps.setInt(3, a.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}