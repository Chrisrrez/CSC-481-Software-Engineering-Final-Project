package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AlertRepository extends JpaRepository<Alert, Integer> {

    @Query("SELECT a FROM Alert a WHERE a.patient_id = :patientId")
    List<Alert> findByPatientId(@Param("patientId") Integer patientId);
}