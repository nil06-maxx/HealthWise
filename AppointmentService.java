package service;

import model.*;
import repository.*;

import java.util.List;

public class AppointmentService {

    private AppointmentRepository repo;
    private UserRepository userRepo;

    public AppointmentService(AppointmentRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    public void bookAppointment(int patientId, int doctorId, String date) {
        Appointment a = new Appointment(0, patientId, doctorId, date, AppointmentStatus.BOOKED, "");
        repo.addAppointment(a);
    }

    public List<Appointment> getAllAppointments() {
        return repo.getAll();
    }

    public List<Appointment> getAppointmentsByDoctor(int doctorId) {
        return repo.getByDoctorId(doctorId);
    }

    public void addPrescription(int id, int doctorId, String prescription) {
        Appointment a = repo.getById(id);
        a.setPrescription(prescription);
        repo.update(a);
    }

    public void markCompleted(int id, int doctorId) {
        Appointment a = repo.getById(id);
        a.setStatus(AppointmentStatus.COMPLETED);
        repo.update(a);
    }
}