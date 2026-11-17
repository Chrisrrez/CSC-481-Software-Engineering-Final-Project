
create TABLE cargiver_Patient (
    caregiver_id int references users(user_id), 
    patient_id int references users(user_id),
    created at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    
    primary key (cargiver_id, patient_id),

    check (cargiver_id <> patient_id)

);

