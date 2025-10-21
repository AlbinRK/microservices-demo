package com.clinic.appointment_service.clients;

import com.clinic.appointment_service.dtos.PatientDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="patient-service")
public interface PatientClient {
    @GetMapping("/patients/{id}")
    PatientDto getPatientById(@PathVariable("id") Integer id);
}