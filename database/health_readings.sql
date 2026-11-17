
CREATE TABLE health_readings (
    reading_id SERIAL PRIMARY KEY,

    patient_id INTEGER NOT NULL
        REFERENCES users(user_id),

    measurement_type VARCHAR(30) NOT NULL,

    measurement_value NUMERIC(8,2) NOT NULL,

    unit VARCHAR(20) NOT NULL,

    recorded_at TIMESTAMPTZ
        DEFAULT CURRENT_TIMESTAMP
);


