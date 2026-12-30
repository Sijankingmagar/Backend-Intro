package com.clinic.clinic_manager.Controller;

import com.clinic.clinic_manager.DoctorRepository;
import com.clinic.clinic_manager.entity.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins="*")
public class DoctorController {
@Autowired
    private DoctorRepository doctorRepository;
@GetMapping
    public List<Doctor> getAllDoctor(){
    return doctorRepository.findAll();
}
@PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor){
    return doctorRepository.save(doctor);
}
}
