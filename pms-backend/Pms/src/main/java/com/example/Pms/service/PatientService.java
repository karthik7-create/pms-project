package com.example.Pms.service;

import java.util.List;
import com.example.Pms.model.PatientModel;
import com.example.Pms.model.PatientModel;

public interface PatientService {

    PatientModel savePatient(PatientModel patient);

    List<PatientModel> getAllPatients();


    List<PatientModel> findByName(String name);

    List<PatientModel> saveAllPatients(List<PatientModel> patients);


    PatientModel   getPatientById(Long id);

    PatientModel updatePatient(Long id, PatientModel patient);

    void deletePatient(Long id);
}
