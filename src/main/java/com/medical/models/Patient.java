package com.medical.models;

public class Patient extends User {
    private String contact;

    public Patient(String id, String name, String contact) {
        super(id, name);
        this.contact = contact;
    }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    @Override
    public String getRole() { return "Patient"; }

    @Override
    public String toFileString() {
        return id + "|" + name + "|" + contact;
    }

    public static Patient fromFileString(String line) {
        String[] parts = line.split("\\|");
        return new Patient(parts[0], parts[1], parts[2]);
    }
}
