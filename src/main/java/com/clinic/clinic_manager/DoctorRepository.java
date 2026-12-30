package com.clinic.clinic_manager;

import com.clinic.clinic_manager.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
