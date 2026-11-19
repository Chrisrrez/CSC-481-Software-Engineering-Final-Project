package com.example.demo;

import java.time.OffsetDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "alerts")
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer alert_id;

    private Integer patient_id;
    private Integer reading_id;
    private String alert_type;
    private String severity;
    private String message;
    private String status;
    private OffsetDateTime created_at;

    @PrePersist
    protected void onCreate() {
        if (this.created_at == null) {
            this.created_at = OffsetDateTime.now();
        }
    }

    public Integer getAlert_id() { return alert_id; }
    public void setAlert_id(Integer alert_id) { this.alert_id = alert_id; }

    public Integer getPatient_id() { return patient_id; }
    public void setPatient_id(Integer patient_id) { this.patient_id = patient_id; }

    public Integer getReading_id() { return reading_id; }
    public void setReading_id(Integer reading_id) { this.reading_id = reading_id; }

    public String getAlert_type() { return alert_type; }
    public void setAlert_type(String alert_type) { this.alert_type = alert_type; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public OffsetDateTime getCreated_at() { return created_at; }
    public void setCreated_at(OffsetDateTime created_at) { this.created_at = created_at; }
}