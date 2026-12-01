package com.example.healthalert;

final class HealthReading {
        final int heartRate, oxygen, systolic, diastolic, hrv;
        final long recordedAt;

        HealthReading(int heartRate, int oxygen, int systolic, int diastolic,
                      int hrv, long recordedAt) {
            this.heartRate = heartRate;
            this.oxygen = oxygen;
            this.systolic = systolic;
            this.diastolic = diastolic;
            this.hrv = hrv;
            this.recordedAt = recordedAt;
        }
    }
