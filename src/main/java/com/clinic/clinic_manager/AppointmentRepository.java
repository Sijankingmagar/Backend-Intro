package com.clinic.clinic_manager;


import com.clinic.clinic_manager.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}

