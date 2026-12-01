package com.example.healthalert;

// Single demo patient, shared only within the running app.
// Replace this repository with authenticated backend calls later.
final class ReadingRepository {
    private static HealthReading latest;

    static void save(HealthReading reading) {
        latest = reading;
    }

    static HealthReading getLatest() {
        return latest;
    }

    static void clear() {
        latest = null;
    }
}
