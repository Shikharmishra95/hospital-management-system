

INSERT INTO insurance (id, policy_number, valid_until, provider, created_at)
VALUES
    (1,'HDFC001','2030-12-31','HDFC',NOW()),
    (2,'ICICI002','2031-05-20','ICICI',NOW()),
    (3,'LIC003','2029-11-15','LIC',NOW()),
    (4,'STAR004','2032-01-10','STAR',NOW()),
    (5,'MAX005','2033-07-25','MAX',NOW());



-- =========================
-- PATIENT TABLE
-- =========================

INSERT INTO patient (id,name,gmail,dob,blood_group,patient_insurance_id)
VALUES
    (1,'Shiva','shiva@gmail.com','2002-05-10','B+',1),
    (2,'Aman','aman@gmail.com','2001-06-15','O+',2),
    (3,'Ravi','ravi@gmail.com','2000-01-25','A+',3),
    (4,'Neha','neha@gmail.com','2003-03-19','AB+',4),
    (5,'Priya','priya@gmail.com','2002-10-30','O-',5);




INSERT INTO doctor (id,name,specialty,gmail)
VALUES
    (1,'Dr Sharma','Cardiologist','sharma@hospital.com'),
    (2,'Dr Mehta','Dermatologist','mehta@hospital.com'),
    (3,'Dr Khan','Orthopedic','khan@hospital.com'),
    (4,'Dr Singh','Neurologist','singh@hospital.com'),
    (5,'Dr Patel','General Physician','patel@hospital.com');



-- =========================
-- APPOINTMENT TABLE
-- =========================

-- INSERT INTO appointment (id,appointment_date,reason,patient_id,doctor_id)
-- VALUES
--     (1,'2026-02-15','Fever',1,5),
--     (2,'2026-02-16','Skin Allergy',2,2),
--     (3,'2026-02-17','Chest Pain',3,1),
--     (4,'2026-02-18','Back Pain',4,3),
--     (5,'2026-02-19','Headache',5,4);