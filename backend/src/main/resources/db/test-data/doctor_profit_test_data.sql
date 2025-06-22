-- First, let's check existing medical procedures and use their IDs
SELECT id, name, cost FROM medical_procedure LIMIT 5;


ALTER TABLE department ALTER COLUMN doctor_id DROP NOT NULL;
ALTER TABLE patient ALTER COLUMN medical_history_id DROP NOT NULL;


-- Create location
INSERT INTO location (id, name)
VALUES
    (1000, 'Wąchock')
ON CONFLICT (id) DO NOTHING;


-- Create departments (initially without head doctors)
INSERT INTO department (id, name, doctor_id, location_id)
VALUES
    (1, 'Kardiologia', NULL, 1000),
    (2, 'Neurologia', NULL, 1000)
ON CONFLICT (id) DO NOTHING;

-- Create test doctors
INSERT INTO doctor (id, first_name, last_name, specialization, mobile, email, department_id)
VALUES
    (1, 'Jan', 'Kowalski', 'Kardiolog', '123456789', 'jan.kowalski@hospital.com', 1),
    (2, 'Anna', 'Nowak', 'Neurolog', '234567890', 'anna.nowak@hospital.com', 2),
    (3, 'Piotr', 'Wiśniewski', 'Kardiolog', '345678901', 'piotr.wisniewski@hospital.com', 1),
    (4, 'Maria', 'Wójcik', 'Neurolog', '456789012', 'maria.wojcik@hospital.com', 2),
    (5, 'Tomasz', 'Lewandowski', 'Kardiolog', '567890123', 'tomasz.lewandowski@hospital.com', 1)
ON CONFLICT (id) DO NOTHING;

-- Update departments with head doctors
UPDATE department SET doctor_id = 1 WHERE id = 1;  -- Jan Kowalski as head of Cardiology
UPDATE department SET doctor_id = 2 WHERE id = 2;  -- Anna Nowak as head of Neurology

-- Create hospital rooms
INSERT INTO hospital_room (id, type, department_id)
VALUES
    (1, 'cardiology-room', 1),  -- Cardiology room
    (2, 'cardiology-room', 1),  -- Cardiology room
    (3, 'neurology-room', 2),  -- Neurology room
    (4, 'neurology-room', 2)   -- Neurology room
ON CONFLICT (id) DO NOTHING;

-- Create test patients
INSERT INTO patient (id, first_name, last_name, mobile, email)
VALUES
    (1, 'Adam', 'Nowak', '111222333', 'adam.nowak@email.com'),
    (2, 'Ewa', 'Kowalska', '222333444', 'ewa.kowalska@email.com'),
    (3, 'Marek', 'Wiśniewski', '333444555', 'marek.wisniewski@email.com'),
    (4, 'Anna', 'Wójcik', '444555666', 'anna.wojcik@email.com'),
    (5, 'Piotr', 'Lewandowski', '555666777', 'piotr.lewandowski@email.com')
ON CONFLICT (id) DO NOTHING;

-- Create medical histories
INSERT INTO medical_history (id, patient_id)
VALUES
    (1, 1),
    (2, 2),
    (3, 3),
    (4, 4),
    (5, 5)
ON CONFLICT (id) DO NOTHING;


UPDATE patient SET medical_history_id = 1 WHERE id = 1;
UPDATE patient SET medical_history_id = 2 WHERE id = 2;
UPDATE patient SET medical_history_id = 3 WHERE id = 3;
UPDATE patient SET medical_history_id = 4 WHERE id = 4;
UPDATE patient SET medical_history_id = 5 WHERE id = 5;


-- Create shifts for doctors
INSERT INTO shift (id, date, time_left, doctor_id)
VALUES
    -- Doctor 1 shifts
    (3001, CURRENT_DATE - INTERVAL '2 days', 8.0, 1),
    (3002, CURRENT_DATE - INTERVAL '1 day', 8.0, 1),
    (3003, CURRENT_DATE, 8.0, 1),

    -- Doctor 2 shifts
    (3004, CURRENT_DATE - INTERVAL '2 months', 8.0, 2),
    (3005, CURRENT_DATE - INTERVAL '2 months', 8.0, 2),
    (3006, CURRENT_DATE - INTERVAL '1 month', 8.0, 2),

    -- Doctor 3 shifts
    (3007, CURRENT_DATE - INTERVAL '1 year', 8.0, 3),
    (3008, CURRENT_DATE - INTERVAL '1 year', 8.0, 3),
    (3009, CURRENT_DATE - INTERVAL '6 months', 8.0, 3),

    -- Doctor 4 shifts
    (3010, CURRENT_DATE - INTERVAL '5 months', 8.0, 4),
    (3011, CURRENT_DATE - INTERVAL '3 months', 8.0, 4),
    (3012, CURRENT_DATE - INTERVAL '1 month', 8.0, 4),

    -- Doctor 5 shifts
    (3013, CURRENT_DATE - INTERVAL '2 weeks', 8.0, 5),
    (3014, CURRENT_DATE - INTERVAL '1 week', 8.0, 5),
    (3015, CURRENT_DATE, 8.0, 5)
ON CONFLICT (id) DO NOTHING;

-- Insert test scheduled procedures for different doctors and dates
INSERT INTO scheduled_medical_procedures (id, date, status, doctor_id, hospital_room_id, medical_procedure_id, patient_id, procedure_time)
VALUES
    -- Doctor 1 (recent procedures)
    (2001, CURRENT_DATE - INTERVAL '2 days', 'C', 1, 1, 1001, 1, 2.0),
    (2002, CURRENT_DATE - INTERVAL '1 day', 'C', 1, 1, 1002, 1, 3.0),
    (2003, CURRENT_DATE, 'C', 1, 1, 1003, 1, 1.0),

    -- Doctor 2 (older procedures)
    (2004, CURRENT_DATE - INTERVAL '2 months', 'C', 2, 3, 1001, 2, 2.0),
    (2005, CURRENT_DATE - INTERVAL '2 months', 'C', 2, 3, 1002, 2, 1.0),
    (2006, CURRENT_DATE - INTERVAL '1 month', 'C', 2, 3, 1004, 2, 5.0),

    -- Doctor 3 (very old procedures)
    (2007, CURRENT_DATE - INTERVAL '1 year', 'C', 3, 2, 1001, 3, 1.0),
    (2008, CURRENT_DATE - INTERVAL '1 year', 'C', 3, 2, 1003, 3, 2.0),
    (2009, CURRENT_DATE - INTERVAL '6 months', 'C', 3, 2, 1005, 3, 3.0),

    -- Doctor 4 (mixed dates)
    (2010, CURRENT_DATE - INTERVAL '5 months', 'C', 4, 4, 1001, 4, 0.5),
    (2011, CURRENT_DATE - INTERVAL '3 months', 'C', 4, 4, 1002, 4, 1.0),
    (2012, CURRENT_DATE - INTERVAL '1 month', 'C', 4, 4, 1003, 4, 7.0),

    -- Doctor 5 (recent procedures only)
    (2013, CURRENT_DATE - INTERVAL '2 weeks', 'C', 5, 1, 1004, 5, 2.0),
    (2014, CURRENT_DATE - INTERVAL '1 week', 'C', 5, 1, 1005, 5, 1.0),
    (2015, CURRENT_DATE, 'C', 5, 1, 1001, 5, 5.0)
ON CONFLICT (id) DO NOTHING;



-- Expected results for different time windows:
-- All time:
-- Doctor 1: 200 + 350 + 450 = 1000 zł
-- Doctor 2: 200 + 350 + 300 = 850 zł
-- Doctor 3: 200 + 450 + 250 = 900 zł
-- Doctor 4: 200 + 350 + 450 = 1000 zł
-- Doctor 5: 300 + 250 + 200 = 750 zł

-- Last month:
-- Doctor 1: 200 + 350 + 450 = 1000 zł
-- Doctor 2: 300 zł
-- Doctor 3: 0 zł
-- Doctor 4: 450 zł
-- Doctor 5: 300 + 250 + 200 = 750 zł

-- Last 3 months:
-- Doctor 1: 200 + 350 + 450 = 1000 zł
-- Doctor 2: 300 zł
-- Doctor 3: 0 zł
-- Doctor 4: 350 + 450 = 800 zł
-- Doctor 5: 300 + 250 + 200 = 750 zł

-- Last 6 months:
-- Doctor 1: 200 + 350 + 450 = 1000 zł
-- Doctor 2: 300 zł
-- Doctor 3: 250 zł
-- Doctor 4: 200 + 350 + 450 = 1000 zł
-- Doctor 5: 300 + 250 + 200 = 750 zł

-- Last year:
-- Doctor 1: 200 + 350 + 450 = 1000 zł
-- Doctor 2: 200 + 350 + 300 = 850 zł
-- Doctor 3: 200 + 450 + 250 = 900 zł
-- Doctor 4: 200 + 350 + 450 = 1000 zł
-- Doctor 5: 300 + 250 + 200 = 750 zł