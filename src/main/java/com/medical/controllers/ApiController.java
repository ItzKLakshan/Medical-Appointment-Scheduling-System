package com.medical.controllers;

import com.medical.models.Appointment;
import com.medical.models.Doctor;
import com.medical.models.Patient;
import com.medical.services.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private DataService dataService;

    @GetMapping("/appointments")
    public List<Appointment> getAppointments() {
        return dataService.getAppointments();
    }

    @PostMapping("/appointments")
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        appointment.setId(UUID.randomUUID().toString());
        appointment.setStatus("Scheduled");
        dataService.saveAppointment(appointment);
        return appointment;
    }

    @DeleteMapping("/appointments/{id}")
    public String deleteAppointment(@PathVariable String id) {
        dataService.deleteAppointment(id);
        return "Deleted successfully";
    }

    @GetMapping("/patients")
    public List<Patient> getPatients() {
        return dataService.getPatients();
    }

    @PostMapping("/patients")
    public Patient createPatient(@RequestBody Patient patient) {
        patient.setId(UUID.randomUUID().toString());
        if(patient.getName() == null || patient.getName().isEmpty()) return null;
        dataService.savePatient(patient);
        return patient;
    }

    @GetMapping("/doctors")
    public List<Doctor> getDoctors() {
        return dataService.getDoctors();
    }

    @PostMapping("/doctors")
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        doctor.setId(UUID.randomUUID().toString());
        if(doctor.getName() == null || doctor.getName().isEmpty()) return null;
        dataService.saveDoctor(doctor);
        return doctor;
    }
}
