CREATE OR REPLACE FUNCTION get_patient_appointments_by_month(
    in_patient_id BIGINT,
    in_year INT,
    in_month INT
)
    RETURNS TABLE (
                      appointment_id BIGINT,
                      appointment_date DATE,
                      appointment_time REAL,
                      reason VARCHAR(255),
                      status CHAR,
                      doctor_id BIGINT
                  )
AS $$
BEGIN
    RETURN QUERY
        SELECT
            a.id,
            a.appointment_date,
            a.appointment_time,
            a.reason,
            a.status,
            a.doctor_id
        FROM appointment a
                 JOIN medical_history mh ON a.medical_history_id = mh.id
        WHERE mh.patient_id = in_patient_id
          AND EXTRACT(YEAR FROM a.appointment_date) = in_year
          AND EXTRACT(MONTH FROM a.appointment_date) = in_month;
END;
$$ LANGUAGE plpgsql;
