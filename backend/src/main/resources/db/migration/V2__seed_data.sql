-- ============================================================================
-- V2__seed_data.sql
-- Flyway migration for seeding initial data (from CLI pre-seeded records)
-- ============================================================================

-- Seed: 5 Doctors
INSERT INTO doctors (doctor_id, name, specialization, sex, salary) VALUES
('DOC001', 'Dr.Ghanendra', 'ENT', 'MALE', 3000.00),
('DOC002', 'Dr.Vikram', 'Physician', 'MALE', 4000.00),
('DOC003', 'Dr.Rekha', 'Surgeon', 'FEMALE', 3500.00),
('DOC004', 'Dr.Pramod', 'Artho', 'MALE', 3200.00),
('DOC005', 'Dr.Angel', 'Pediatrics', 'OTHER', 4500.00);

-- Seed: 6 Patients (one for each admission status)
INSERT INTO patients (patient_id, name, disease, sex, admission_status, age) VALUES
('PAT001', 'Pankaj', 'Cancer', 'MALE', 'ADMITTED', 30),
('PAT002', 'Sumit', 'Cold', 'MALE', 'DISCHARGED', 23),
('PAT003', 'Alok', 'Malaria', 'MALE', 'REGISTERED', 45),
('PAT004', 'Ravi', 'Diabetes', 'MALE', 'ADMITTED', 25),
('PAT005', 'Neha', 'Fever', 'FEMALE', 'OUTPATIENT', 28),
('PAT006', 'Sam', 'Allergy', 'OTHER', 'EMERGENCY', 32);

-- Seed: 4 Medicines
INSERT INTO medicines (medicine_code, name, category, expiry_date, price, quantity) VALUES
('MED001', 'Corex', 'Tablet', '2017-05-09', 55.00, 8),
('MED002', 'Nytra', 'Tablet', '2015-04-04', 500.00, 5),
('MED003', 'Brufa', 'Tablet', '2017-07-12', 50.00, 56),
('MED004', 'Pride', 'Tablet', '2012-04-12', 1100.00, 100);

-- Seed: 4 Lab Facilities
INSERT INTO lab_facilities (lab_code, name, location, test_type, available_tests, turn_around_time) VALUES
('LAB001', 'X-ray', 'Radiology Wing', 'Radiology', 'X-ray, MRI', '1-2 hours'),
('LAB002', 'CT Scan', 'Radiology Wing', 'Radiology', 'CT Scan, MRI', '2-3 hours'),
('LAB003', 'OR Scan', 'Radiology Wing', 'Radiology', 'Ultrasound', '30-60 mins'),
('LAB004', 'Blood Bank', 'Laboratory', 'Haematology', 'Blood Tests, Typing', '1-2 hours');

-- Seed: 4 Facilities
INSERT INTO facilities (facility_code, name, location, capacity, available_beds) VALUES
('FAC001', 'Ambulance', 'Main Entrance', 5, 5),
('FAC002', 'Admit Facility', 'Admission Wing', 50, 45),
('FAC003', 'Canteen', 'Ground Floor', 100, 100),
('FAC004', 'Emergency', 'Emergency Wing', 20, 18);

-- Seed: 4 Staff members
INSERT INTO staff (staff_id, name, sex, salary, designation, department) VALUES
('STF001', 'Prakash', 'MALE', 5000.00, 'Worker', 'Maintenance'),
('STF002', 'Komal', 'FEMALE', 2000.00, 'Nurse', 'Medical'),
('STF003', 'Raju', 'MALE', 5000.00, 'Worker', 'Maintenance'),
('STF004', 'Rani', 'FEMALE', 20000.00, 'Nurse', 'Medical');