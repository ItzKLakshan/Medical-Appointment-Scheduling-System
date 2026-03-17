package com.medical.models;

public class Doctor extends User {
    private String specialization;

    public Doctor(String id, String name, String specialization) {
        super(id, name);
        this.specialization = specialization;
    }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    @Override
    public String getRole() { return "Doctor"; }

    @Override
    public String toFileString() {
        return id + "|" + name + "|" + specialization;
    }

    public static Doctor fromFileString(String line) {
        String[] parts = line.split("\\|");
        return new Doctor(parts[0], parts[1], parts[2]);
    }
}
