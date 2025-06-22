-- Funkcja sprawdzająca czas dostępny na zmianie
CREATE OR REPLACE FUNCTION check_shift_time_before_appointment_insert()
    RETURNS TRIGGER AS $$
DECLARE
    available_time FLOAT;
BEGIN
    -- Jeśli to UPDATE, sprawdź czy istotne pola się zmieniły
    IF TG_OP = 'UPDATE' THEN
        IF NEW.doctor_id IS NOT DISTINCT FROM OLD.doctor_id AND
           NEW.appointment_date IS NOT DISTINCT FROM OLD.appointment_date AND
           NEW.appointment_time IS NOT DISTINCT FROM OLD.appointment_time THEN
            -- Nic istotnego się nie zmieniło – pomiń sprawdzanie
            RETURN NEW;
        END IF;
    END IF;

    -- Pobranie dostępnego czasu w zmianie
    SELECT s.time_left
    INTO available_time
    FROM shift s
    WHERE s.doctor_id = NEW.doctor_id
      AND s.date = NEW.appointment_date
    LIMIT 1;

    IF available_time IS NULL THEN
        RAISE EXCEPTION 'No shift found for doctor % on date %', NEW.doctor_id, NEW.appointment_date;
    END IF;

    IF available_time < NEW.appointment_time THEN
        RAISE EXCEPTION 'Not enough time left in shift. Required: %, Available: %', NEW.appointment_time, available_time;
    END IF;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;


-- Trigger aktywujący funkcję przed dodaniem wizyty
DROP TRIGGER IF EXISTS trg_check_shift_time_for_appointment ON appointment;
CREATE TRIGGER trg_check_shift_time_for_appointment
-- CREATE OR REPLACE TRIGGER trg_check_shift_time_for_appointment
    BEFORE INSERT OR UPDATE ON appointment
    FOR EACH ROW
EXECUTE FUNCTION check_shift_time_before_appointment_insert();
