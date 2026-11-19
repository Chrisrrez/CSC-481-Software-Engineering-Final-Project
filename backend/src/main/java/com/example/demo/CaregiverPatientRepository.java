package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CaregiverPatientRepository extends JpaRepository<CaregiverPatient, CaregiverPatientId>{
}
