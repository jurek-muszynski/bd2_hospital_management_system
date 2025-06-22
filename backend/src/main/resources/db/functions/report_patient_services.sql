CREATE OR REPLACE FUNCTION report_patient_services(time_window TEXT)
RETURNS TABLE (
    patient_id INT,
    first_name TEXT,
    last_name TEXT,
    appointment_count INT,
    diagnosis_count INT,
    lab_test_count INT,
    prescription_count INT,
    procedure_count INT
)
AS $$
BEGIN
    RETURN QUERY
        SELECT
            p.id::INT AS patient_id,
            COALESCE(p.first_name, 'no_patient_name')::TEXT AS first_name,
            COALESCE(p.last_name,  'no_patient_surname')::TEXT AS last_name,
            (
                SELECT
                    COUNT(*)
                FROM
                    appointment a
                JOIN
                    medical_history mh
                    ON a.medical_history_id = mh.id
                WHERE
                    mh.patient_id = p.id
                    AND (
                        time_window = 'all_time'
                        OR (time_window = 'year'      AND a.appointment_date >= CURRENT_DATE - INTERVAL '1 year')
                        OR (time_window = '6_months'  AND a.appointment_date >= CURRENT_DATE - INTERVAL '6 months')
                        OR (time_window = '3_months'  AND a.appointment_date >= CURRENT_DATE - INTERVAL '3 months')
                        OR (time_window = '1_month'   AND a.appointment_date >= CURRENT_DATE - INTERVAL '1 month')
                    )
            )::INT AS appointment_count,
            (
                SELECT
                    COUNT(*)
                FROM
                    diagnosis d
                JOIN
                    medical_history mh
                    ON d.medical_history_id = mh.id
                WHERE
                    mh.patient_id = p.id
                    AND (
                        time_window = 'all_time'
                        OR (time_window = 'year'      AND mh.start_date >= CURRENT_DATE - INTERVAL '1 year')
                        OR (time_window = '6_months'  AND mh.start_date >= CURRENT_DATE - INTERVAL '6 months')
                        OR (time_window = '3_months'  AND mh.start_date >= CURRENT_DATE - INTERVAL '3 months')
                        OR (time_window = '1_month'   AND mh.start_date >= CURRENT_DATE - INTERVAL '1 month')
                    )
            )::INT AS diagnosis_count,
            (
                SELECT
                    COUNT(*)
                FROM
                    lab_test lt
                JOIN
                    medical_history mh
                    ON lt.medical_history_id = mh.id
                WHERE
                    mh.patient_id = p.id
                    AND (
                        time_window = 'all_time'
                        OR (time_window = 'year'      AND lt.date_requested >= CURRENT_DATE - INTERVAL '1 year')
                        OR (time_window = '6_months'  AND lt.date_requested >= CURRENT_DATE - INTERVAL '6 months')
                        OR (time_window = '3_months'  AND lt.date_requested >= CURRENT_DATE - INTERVAL '3 months')
                        OR (time_window = '1_month'   AND lt.date_requested >= CURRENT_DATE - INTERVAL '1 month')
                    )
            )::INT AS lab_test_count,
            (
                SELECT
                    COUNT(*)
                FROM
                    prescription pr
                WHERE
                    pr.patient_id = p.id
                    AND (
                        time_window = 'all_time'
                        OR (time_window = 'year'      AND pr.start_date >= CURRENT_DATE - INTERVAL '1 year')
                        OR (time_window = '6_months'  AND pr.start_date >= CURRENT_DATE - INTERVAL '6 months')
                        OR (time_window = '3_months'  AND pr.start_date >= CURRENT_DATE - INTERVAL '3 months')
                        OR (time_window = '1_month'   AND pr.start_date >= CURRENT_DATE - INTERVAL '1 month')
                    )
            )::INT AS prescription_count,
            (
                SELECT
                    COUNT(*)
                FROM
                    scheduled_medical_procedures sp
                WHERE
                    sp.patient_id = p.id
                    AND (
                        time_window = 'all_time'
                        OR (time_window = 'year'      AND sp.date >= CURRENT_DATE - INTERVAL '1 year')
                        OR (time_window = '6_months'  AND sp.date >= CURRENT_DATE - INTERVAL '6 months')
                        OR (time_window = '3_months'  AND sp.date >= CURRENT_DATE - INTERVAL '3 months')
                        OR (time_window = '1_month'   AND sp.date >= CURRENT_DATE - INTERVAL '1 month')
                    )
            )::INT AS procedure_count
        FROM patient p;
END;
$$ LANGUAGE plpgsql;
