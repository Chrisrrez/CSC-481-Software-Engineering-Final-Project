package com.example.demo;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "health_readings")
public class HealthReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer reading_id;

    private Integer patient_id;
    private String measurement_type;
    private BigDecimal measurement_value;
    private String unit;
    private OffsetDateTime recorded_at;

    @PrePersist
    protected void onCreate() {
    if (this.recorded_at == null) {
            this.recorded_at = OffsetDateTime.now();
        }
    }

    public Integer getReading_id() { return reading_id; }
    public void setReading_id(Integer reading_id) { this.reading_id = reading_id; }

    public Integer getPatient_id() { return patient_id; }
    public void setPatient_id(Integer patient_id) { this.patient_id = patient_id; }

    public String getMeasurement_type() { return measurement_type; }
    public void setMeasurement_type(String measurement_type) { this.measurement_type = measurement_type; }

    public BigDecimal getMeasurement_value() { return measurement_value; }
    public void setMeasurement_value(BigDecimal measurement_value) { this.measurement_value = measurement_value; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public OffsetDateTime getRecorded_at() { return recorded_at; }
    public void setRecorded_at(OffsetDateTime recorded_at) { this.recorded_at = recorded_at; }
}
