package com.example.demo;

import java.time.OffsetDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "cargiver_patient")
@IdClass(CaregiverPatientId.class)
public class CaregiverPatient {

    @Id
    private Integer caregiver_id;

    @Id
    private Integer patient_id;

    private OffsetDateTime created_at;

    @PrePersist
    protected void onCreate() {
        if (this.created_at == null) {
            this.created_at = OffsetDateTime.now();
        }
    }

    public Integer getCaregiver_id() { return caregiver_id; }
    public void setCaregiver_id(Integer caregiver_id) { this.caregiver_id = caregiver_id; }

    public Integer getPatient_id() { return patient_id; }
    public void setPatient_id(Integer patient_id) { this.patient_id = patient_id; }

    public OffsetDateTime getCreated_at() { return created_at; }
    public void setCreated_at(OffsetDateTime created_at) { this.created_at = created_at; }
}