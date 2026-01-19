package com.example.Pms.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.Pms.model.PatientModel;
import com.example.Pms.service.PatientService;

@RestController
@RequestMapping("/patients")
@CrossOrigin(origins = "*")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // ===============================
    // POST - Add single patient
    // ===============================
    @PostMapping
    public PatientModel addPatient(@RequestBody PatientModel patient) {
        return patientService.savePatient(patient);
    }

    // ===============================
    // POST - Add multiple patients
    // ===============================
    @PostMapping("/bulk")
    public List<PatientModel> addPatients(@RequestBody List<PatientModel> patients) {
        return patientService.saveAllPatients(patients);
    }
    
    // ===============================
    // GET - Get all patients
    // ===============================
    @GetMapping
    public List<PatientModel> getAllPatients() {
        return patientService.getAllPatients();
    }


    @GetMapping("/search")
    public List <PatientModel> searchByName(@RequestParam String name)
    {
        return patientService.findByName(name);
    }

    // ===============================
    // GET - Get patient by ID
    // ===============================
    @GetMapping("/{id}")
    public PatientModel getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }

    // ===============================
    // PUT - Update patient
    // ===============================
    @PutMapping("/{id}")
    public PatientModel updatePatient(
            @PathVariable Long id,
            @RequestBody PatientModel patient) {

        return patientService.updatePatient(id, patient);
    }

    // ===============================
    // DELETE - Delete patient
    // ===============================
    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return "Patient deleted successfully";
    }
}


