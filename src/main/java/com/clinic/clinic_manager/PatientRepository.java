package com.clinic.clinic_manager;

import com.clinic.clinic_manager.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
