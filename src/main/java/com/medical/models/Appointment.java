package com.medical.models;

public class Appointment {
    private String id;
    private String patientName;
    private String doctorName;
    private String date; // YYYY-MM-DD
    private String status; // Scheduled, Cancelled

    public Appointment() {}

    public Appointment(String id, String patientName, String doctorName, String date, String status) {
        this.id = id;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.date = date;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String toFileString() {
        return id + "|" + patientName + "|" + doctorName + "|" + date + "|" + status;
    }

    public static Appointment fromFileString(String line) {
        String[] parts = line.split("\\|");
        return new Appointment(parts[0], parts[1], parts[2], parts[3], parts[4]);
    }
}
