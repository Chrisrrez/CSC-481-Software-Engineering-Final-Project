package com.example.demo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/caregiver-patient")
public class CaregiverPatientController {

    private final CaregiverPatientRepository caregiverPatientRepository;

    public CaregiverPatientController(CaregiverPatientRepository caregiverPatientRepository) {
        this.caregiverPatientRepository = caregiverPatientRepository;
    }

    @GetMapping
    public List<CaregiverPatient> getAllLinks() {
        return caregiverPatientRepository.findAll();
    }

    @PostMapping
    public CaregiverPatient createLink(@RequestBody CaregiverPatient link) {
        return caregiverPatientRepository.save(link);
    }
}
