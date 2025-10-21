package com.clinic.appointment_service.services;

import com.clinic.appointment_service.clients.PatientClient;
import com.clinic.appointment_service.dtos.AppointmentDto;
import com.clinic.appointment_service.models.AppointmentDao;
import com.clinic.appointment_service.repositories.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final PatientClient patientClient;
    private final AppointmentRepository appointmentRepository;

    public AppointmentDao createAppointment(AppointmentDto appointmentDto) {
        // Validate patient exists
        patientClient.getPatientById(appointmentDto.getPatientId());

        // Save appointment
        AppointmentDao entity = new AppointmentDao();
        entity.setPatientId(appointmentDto.getPatientId());
        entity.setDate(appointmentDto.getDate());
        entity.setDescription(appointmentDto.getDescription());
        return appointmentRepository.save(entity);
    }
}