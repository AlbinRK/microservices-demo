package com.clinic.patient_service.repositories;

import com.clinic.patient_service.models.PatientDao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<PatientDao, Integer> {
}
