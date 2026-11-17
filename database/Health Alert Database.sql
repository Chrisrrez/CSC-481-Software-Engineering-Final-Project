

-- 1. User Table 

CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
        CHECK (role IN ('PATIENT', 'CAREGIVER')),
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

-- 2. cargiver_Patient Table

create TABLE cargiver_Patient (
    caregiver_id int references users(user_id), 
    patient_id int references users(user_id),
    created at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    
    primary key (cargiver_id, patient_id),

    check (cargiver_id <> patient_id)

);



-- 3. Health readings 



-- 4. Alerts




