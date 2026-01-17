package com.example.Pms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Pms.model.PatientModel;
import com.example.Pms.repository.PatientRepository;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public PatientModel savePatient(PatientModel patient) {
        return patientRepository.save(patient);
    }

    @Override
    public List<PatientModel> getAllPatients() {
        return patientRepository.findAll();
    }

    @Override
    public List<PatientModel> findByName(String name) {
        return patientRepository.findByName(name);

    }

    public List<PatientModel> saveAllPatients(List<PatientModel> patients) {
        return patientRepository.saveAll(patients);
    }


    @Override
    public PatientModel getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
    }

    @Override
    public PatientModel updatePatient(Long id, PatientModel patient) {
        PatientModel existing = getPatientById(id);

        existing.setName(patient.getName());
        existing.setAge(patient.getAge());
        existing.setGender(patient.getGender());
        existing.setPhone(patient.getPhone());
        existing.setDisease(patient.getDisease());

        return patientRepository.save(existing);
    }

    @Override
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}
