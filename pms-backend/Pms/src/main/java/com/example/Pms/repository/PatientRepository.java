package com.example.Pms.repository;

import com.example.Pms.model.PatientModel;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Pms.model.PatientModel;

import java.util.List;

public interface PatientRepository extends JpaRepository<PatientModel, Long>
{

    List<PatientModel> findByName(String name);
}
