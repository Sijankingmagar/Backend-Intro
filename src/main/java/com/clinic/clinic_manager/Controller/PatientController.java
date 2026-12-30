package com.clinic.clinic_manager.Controller;

import com.clinic.clinic_manager.PatientRepository;
import com.clinic.clinic_manager.entity.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*")
public class PatientController {
    @Autowired
    private PatientRepository patientRepository;
    @GetMapping
    public List<Patient> getAllPatients(){
        return patientRepository.findAll();
    }
    @PostMapping
    public Patient addPatient(@RequestBody Patient patient){
        return patientRepository.save(patient);
    }
}
