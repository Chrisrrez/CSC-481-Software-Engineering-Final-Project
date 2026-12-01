package com.example.healthalert;

import java.util.ArrayList;
import java.util.List;

// Prototype screening rules for adult resting readings, not clinical triage.
final class AlertRules {
    static List<String> check(HealthReading r) {
        List<String> reasons = new ArrayList<>();
        if (r == null) return reasons;
        if (r.heartRate < 60 || r.heartRate > 100)
            reasons.add("Heart rate: " + r.heartRate + " bpm (outside demo range 60–100)");
        if (r.oxygen <= 92)
            reasons.add("Oxygen: " + r.oxygen + "% (92% or lower)");
        if (r.systolic >= 140 || r.diastolic >= 90 || r.systolic < 90 || r.diastolic < 60)
            reasons.add("Blood pressure: " + r.systolic + "/" + r.diastolic + " mmHg (outside demo limits)");
        return reasons;
    }
}
