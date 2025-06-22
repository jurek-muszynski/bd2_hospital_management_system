-- Funkcja tworząca historię choroby po dodaniu pacjenta
CREATE OR REPLACE FUNCTION create_medical_history_after_patient_insert()
    RETURNS TRIGGER AS $$
BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM medical_history WHERE patient_id = NEW.id
    ) THEN

        INSERT INTO medical_history (
            id,               -- nowy element!
            start_date,
            patient_id
        )
        VALUES (
                   nextval('medical_history_sequence'),  --sekwencja!
                   CURRENT_DATE,
                   NEW.id
               );
    END IF;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Trigger uruchamiany po dodaniu pacjenta
DROP TRIGGER IF EXISTS trg_create_medical_history_after_patient ON patient;
CREATE TRIGGER trg_create_medical_history_after_patient
-- CREATE OR REPLACE TRIGGER trg_create_medical_history_after_patient
    AFTER INSERT ON patient
    FOR EACH ROW
EXECUTE FUNCTION create_medical_history_after_patient_insert();


