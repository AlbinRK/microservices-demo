package com.clinic.patient_service.services;

import com.clinic.patient_service.mapper.PatientMapper;
import com.clinic.patient_service.models.PatientDao;
import com.clinic.patient_service.models.dtos.PatientDto;
import com.clinic.patient_service.repositories.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public PatientService(PatientRepository patientRepository, PatientMapper patientMapper) {
        this.patientRepository = patientRepository;
        this.patientMapper = patientMapper;
    }

    public PatientDao findById(Integer id) {
        return patientRepository.findById(id).orElse(null);
    }

    @Transactional
    public PatientDto save(PatientDto patientDto){
       PatientDao saved = patientRepository.save(patientMapper.toEntity(patientDto));
       return patientMapper.toDto(saved);

    }
    public List<PatientDao> findAll(){
        return patientRepository.findAll();
    }


}
