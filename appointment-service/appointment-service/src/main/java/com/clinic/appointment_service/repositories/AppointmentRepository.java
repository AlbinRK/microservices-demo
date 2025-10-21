package com.clinic.appointment_service.repositories;

import com.clinic.appointment_service.models.AppointmentDao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<AppointmentDao, Integer> {
}
