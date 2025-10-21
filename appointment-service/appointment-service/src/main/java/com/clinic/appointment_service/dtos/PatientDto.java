package com.clinic.appointment_service.dtos;


import lombok.Data;

@Data
public class PatientDto {
    private Integer id;
    private String name;
    private Integer age;
    private String gender;
}