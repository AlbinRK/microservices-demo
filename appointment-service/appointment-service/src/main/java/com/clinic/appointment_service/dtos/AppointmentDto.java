package com.clinic.appointment_service.dtos;


import lombok.Data;

@Data
public class AppointmentDto {
    private Integer patientId;
    private String date;
    private String description;
}