package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface HealthReadingRepository extends JpaRepository<HealthReading, Integer> {

    @Query("SELECT h FROM HealthReading h WHERE h.patient_id = :patientId")
    List<HealthReading> findByPatientId(@Param("patientId") Integer patientId);
}