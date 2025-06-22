CREATE OR REPLACE FUNCTION check_shift_time_before_scheduled_procedure_insert()
    RETURNS TRIGGER AS $$
DECLARE
    available_time FLOAT;
BEGIN
    -- Dla UPDATE: sprawdź, czy kluczowe pola się zmieniły
    IF TG_OP = 'UPDATE' THEN
        IF NEW.doctor_id IS NOT DISTINCT FROM OLD.doctor_id AND
           NEW.date IS NOT DISTINCT FROM OLD.date AND
           NEW.procedure_time IS NOT DISTINCT FROM OLD.procedure_time THEN
            RETURN NEW; -- Nic się nie zmieniło, nie trzeba sprawdzać
        END IF;
    END IF;

    -- Pobierz pozostały czas w zmianie
    SELECT s.time_left
    INTO available_time
    FROM shift s
    WHERE s.doctor_id = NEW.doctor_id
      AND s.date = NEW.date
    LIMIT 1;

    IF available_time IS NULL THEN
        RAISE EXCEPTION 'No shift found for doctor % on date %', NEW.doctor_id, NEW.date;
    END IF;

    IF available_time < NEW.procedure_time THEN
        RAISE EXCEPTION 'Not enough time left in shift. Required: %, Available: %',
            NEW.procedure_time, available_time;
    END IF;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;


DROP TRIGGER IF EXISTS trg_check_shift_time_for_scheduled_procedure ON scheduled_medical_procedures;
CREATE TRIGGER trg_check_shift_time_for_scheduled_procedure
-- CREATE OR REPLACE TRIGGER trg_check_shift_time_for_scheduled_procedure
    BEFORE INSERT OR UPDATE ON scheduled_medical_procedures
    FOR EACH ROW
EXECUTE FUNCTION check_shift_time_before_scheduled_procedure_insert();
