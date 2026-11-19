package com.example.demo;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health-readings")
public class HealthReadingController {

    private final HealthReadingRepository healthReadingRepository;

    public HealthReadingController(HealthReadingRepository healthReadingRepository) {
        this.healthReadingRepository = healthReadingRepository;
    }

    @GetMapping
    public List<HealthReading> getAllReadings() {
        return healthReadingRepository.findAll();
    }

    @PostMapping
    public HealthReading createReading(@RequestBody HealthReading reading) {
        return healthReadingRepository.save(reading);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HealthReading> getUserById(@PathVariable Integer id) {
        return healthReadingRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/patient/{patientId}")
    public List<HealthReading> getReadingsByPatient(@PathVariable Integer patientId) {
        return healthReadingRepository.findByPatientId(patientId);
    }
}