package com.example.demo;

import java.io.Serializable;
import java.util.Objects;

public class CaregiverPatientId implements Serializable {

    private Integer caregiver_id;
    private Integer patient_id;

    public CaregiverPatientId() {
    }

    public CaregiverPatientId(Integer caregiver_id, Integer patient_id) {
        this.caregiver_id = caregiver_id;
        this.patient_id = patient_id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CaregiverPatientId that)) return false;
        return Objects.equals(caregiver_id, that.caregiver_id)
                && Objects.equals(patient_id, that.patient_id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(caregiver_id, patient_id);
    }
}
