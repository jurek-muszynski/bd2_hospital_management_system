-- Trigger function to append billing after patient service (appointment or scheduled procedure)
CREATE OR REPLACE FUNCTION append_billing_after_patient_service()
RETURNS TRIGGER AS $$
DECLARE
    v_patient_id BIGINT;
    v_cost NUMERIC;
    v_date DATE;
BEGIN
    IF TG_TABLE_NAME = 'scheduled_medical_procedures' THEN
        -- Get patient_id and procedure cost
        v_patient_id := NEW.patient_id;
        SELECT cost INTO v_cost FROM medical_procedure WHERE id = NEW.medical_procedure_id;
        v_date := NEW.date;

        INSERT INTO billing (total_amount, payment_status, date_issued, patient_id)
        VALUES (v_cost, 'N', v_date, v_patient_id);

    ELSIF TG_TABLE_NAME = 'appointment' THEN
        -- Get patient_id from medical_history
        SELECT patient_id INTO v_patient_id FROM medical_history WHERE id = NEW.medical_history_id;
        v_cost := 50;
        v_date := NEW.appointment_date;

        INSERT INTO billing (total_amount, payment_status, date_issued, patient_id)
        VALUES (v_cost, 'N', v_date, v_patient_id);
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Triggers for both tables
DROP TRIGGER IF EXISTS trg_append_billing_after_patient_service ON scheduled_medical_procedures;
CREATE TRIGGER trg_append_billing_after_patient_service
    AFTER INSERT ON scheduled_medical_procedures
    FOR EACH ROW
    EXECUTE FUNCTION append_billing_after_patient_service();

DROP TRIGGER IF EXISTS trg_append_billing_after_patient_service ON appointment;
CREATE TRIGGER trg_append_billing_after_patient_service
    AFTER INSERT ON appointment
    FOR EACH ROW
    EXECUTE FUNCTION append_billing_after_patient_service();
