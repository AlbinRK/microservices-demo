package com.clinic.patient_service.models.dtos;

import jakarta.persistence.*;

import lombok.Data;
@Data
public class PatientDto {

    private Integer id;
    private String name;
    private int age;
    private String gender;
}
