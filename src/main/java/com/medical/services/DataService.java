package com.medical.services;

import com.medical.models.Appointment;
import com.medical.models.Doctor;
import com.medical.models.Patient;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.*;

@Service
public class DataService {

    private final String APPOINTMENTS_FILE = "appointments.txt";
    private final String PATIENTS_FILE = "patients.txt";
    private final String DOCTORS_FILE = "doctors.txt";

    public DataService() {
        // Create files if they don't exist
        createFileIfNotExists(APPOINTMENTS_FILE);
        createFileIfNotExists(PATIENTS_FILE);
        createFileIfNotExists(DOCTORS_FILE);
    }

    private void createFileIfNotExists(String filename) {
        try {
            File file = new File(filename);
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public synchronized void saveAppointment(Appointment app) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(APPOINTMENTS_FILE, true))) {
            bw.write(app.toFileString());
            bw.newLine();
        } catch (IOException e) { e.printStackTrace(); }
    }

    public synchronized List<Appointment> getAppointments() {
        List<Appointment> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(APPOINTMENTS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if(!line.trim().isEmpty()) {
                    list.add(Appointment.fromFileString(line));
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return list;
    }
    
    public synchronized void deleteAppointment(String id) {
        List<Appointment> list = getAppointments();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(APPOINTMENTS_FILE, false))) {
            for (Appointment app : list) {
                if (!app.getId().equals(id)) {
                    bw.write(app.toFileString());
                    bw.newLine();
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    public synchronized void savePatient(Patient p) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PATIENTS_FILE, true))) {
            bw.write(p.toFileString());
            bw.newLine();
        } catch (IOException e) { e.printStackTrace(); }
    }

    public synchronized List<Patient> getPatients() {
        List<Patient> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(PATIENTS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if(!line.trim().isEmpty()) {
                    list.add(Patient.fromFileString(line));
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return list;
    }

    public synchronized void saveDoctor(Doctor d) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DOCTORS_FILE, true))) {
            bw.write(d.toFileString());
            bw.newLine();
        } catch (IOException e) { e.printStackTrace(); }
    }

    public synchronized List<Doctor> getDoctors() {
        List<Doctor> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(DOCTORS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if(!line.trim().isEmpty()) {
                    list.add(Doctor.fromFileString(line));
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return list;
    }
}
