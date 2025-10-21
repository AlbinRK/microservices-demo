package com.clinic.patient_service.mapper;

import com.clinic.patient_service.models.PatientDao;
import com.clinic.patient_service.models.dtos.PatientDto;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {
    public PatientDao toEntity(PatientDto dto){
        PatientDao dao = new PatientDao();
        dao.setId(dto.getId());
        dao.setName(dto.getName());
        dao.setAge(dto.getAge());
        dao.setGender(dto.getGender());
        return dao;
    }
    public PatientDto toDto(PatientDao dao){
        PatientDto dto = new PatientDto();
        dto.setId(dao.getId());
        dto.setName(dao.getName());
        dto.setAge(dao.getAge());
        dto.setGender(dao.getGender());
        return dto;
    }
}
