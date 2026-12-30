package com.clinic.clinic_manager.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "doctors")

public class Doctor {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
    private String name;
private String specialization;
private Double consultationFee;
private boolean available = true;

public Doctor(){

}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(Double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
