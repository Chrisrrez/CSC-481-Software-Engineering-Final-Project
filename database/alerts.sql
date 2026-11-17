CREATE TABLE alerts (
	alert_id SERIAL PRIMARY KEY,

	patient_id INTEGER NOT NULL
		REFERENCES users(user_id),

	reading_id INTEGER
		REFERENCES health_readings(reading_id),

	alert_type VARCHAR(50) NOT NULL,

	severity VARCHAR(20) NOT NULL
		CHECK (severity IN ('LOW', 'MEDIUM', 'HIGH')),

	message TEXT NOT NULL,

	status VARCHAR(20) NOT NULL
		DEFAULT 'PENDING'
		CHECK (status IN ('PENDING', 'ACKNOWLEDGED', 'RESOLVED' )),
	created_at TIMESTAMPTZ
		DEFAULT CURRENT_TIMESTAMP
);