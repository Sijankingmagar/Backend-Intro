package com.clinic.clinic_manager.Controller;

import com.clinic.clinic_manager.AppointmentRepository;
import com.clinic.clinic_manager.DoctorRepository;
import com.clinic.clinic_manager.InvoiceRepository;
import com.clinic.clinic_manager.PatientRepository;
import com.clinic.clinic_manager.entity.Appointment;
import com.clinic.clinic_manager.entity.Doctor;
import com.clinic.clinic_manager.entity.Invoice;
import com.clinic.clinic_manager.entity.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private InvoiceRepository invoiceRepository;


    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @PostMapping
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        Doctor doctor = doctorRepository.findById(appointment.getDoctor().getId()).get();
        Patient patient = patientRepository.findById(appointment.getPatient().getId()).get();

        int countToday = 0;
        for (Appointment existing : appointmentRepository.findAll()) {
            boolean sameDoctor = existing.getDoctor().getId().equals(doctor.getId());
            boolean sameDate = existing.getAppointmentDate().equals(appointment.getAppointmentDate());
            boolean sameTime = existing.getTimeSlot().equals(appointment.getTimeSlot());

            if (!existing.getStatus().equals("CANCELLED") && sameDoctor && sameDate && sameTime) {
                throw new RuntimeException("Doctor is already booked for this time slot!");
            }

            if (sameDate) {
                countToday++;
            }
        }

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setTokenNumber(101 + countToday);

        return appointmentRepository.save(appointment);
    }

    @PutMapping("/{id}/status")
    public Appointment updateStatus(@PathVariable Long id, @RequestParam String status) {
        Appointment appointment = appointmentRepository.findById(id).get();
        appointment.setStatus(status);

        if (status.equals("COMPLETED")) {
            Invoice invoice = new Invoice();
            invoice.setAppointment(appointment);
            invoice.setAmount(appointment.getDoctor().getConsultationFee());
            invoiceRepository.save(invoice);
        }

        return appointmentRepository.save(appointment);
    }
}
