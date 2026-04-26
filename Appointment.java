package model;

public class Appointment {

    private int id;
    private int patientId;
    private int doctorId;
    private String date;
    private AppointmentStatus status;
    private String prescription;

    public Appointment(int id, int patientId, int doctorId, String date, AppointmentStatus status, String prescription) {
       this.id = id;
       this.patientId = patientId;
       this.doctorId = doctorId;
       this.date = date;
       this.status = status;
       this.prescription = prescription;
    }

    public int getId() {
        return id;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getDate() {
        return date;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public String getPrescription() {
        return prescription;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public void setPrescription(String prescription) {
        this.prescription = prescription;
    }

    public void display() {
        System.out.println("Appointment ID: " + id +
                ", Patient ID: " + patientId +
                ", Doctor ID: " + doctorId +
                ", Date: " + date +
                ", Status: " + status +
                ", Prescription: " + (prescription.isEmpty() ? "N/A" : prescription));
    }
}