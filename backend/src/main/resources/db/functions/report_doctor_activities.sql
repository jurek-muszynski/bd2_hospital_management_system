CREATE OR REPLACE FUNCTION report_doctor_activities(time_window TEXT)
RETURNS TABLE (
    doctor_id INT,
    first_name TEXT,
    last_name TEXT,
    appointment_count INT,
    procedure_count INT,
    prescription_count INT
)
AS $$
BEGIN
    RETURN QUERY
        SELECT
            d.id::INT AS doctor_id,
            COALESCE(d.first_name, 'no_doctor_name')::TEXT AS first_name,
            COALESCE(d.last_name, 'no_doctor_surname')::TEXT AS last_name,
            (
                SELECT
                    COUNT(*)
                FROM
                    appointment a
                WHERE
                    a.doctor_id = d.id
                    AND (
                        time_window = 'all_time'
                        OR (time_window = 'year'      AND a.appointment_date >= (CURRENT_DATE - INTERVAL '1 year'))
                        OR (time_window = '6_months'  AND a.appointment_date >= (CURRENT_DATE - INTERVAL '6 months'))
                        OR (time_window = '3_months'  AND a.appointment_date >= (CURRENT_DATE - INTERVAL '3 months'))
                        OR (time_window = '1_month'   AND a.appointment_date >= (CURRENT_DATE - INTERVAL '1 month'))
                    )
            )::INT AS appointment_count,
            (
                SELECT
                    COUNT(*)
                FROM
                    scheduled_medical_procedures sp
                WHERE
                    sp.doctor_id = d.id
                    AND (
                        time_window = 'all_time'
                        OR (time_window = 'year'      AND sp.date >= (CURRENT_DATE - INTERVAL '1 year'))
                        OR (time_window = '6_months'  AND sp.date >= (CURRENT_DATE - INTERVAL '6 months'))
                        OR (time_window = '3_months'  AND sp.date >= (CURRENT_DATE - INTERVAL '3 months'))
                        OR (time_window = '1_month'   AND sp.date >= (CURRENT_DATE - INTERVAL '1 month'))
                    )
            )::INT AS procedure_count,
            (
                SELECT
                    COUNT(*)
                FROM
                    prescription pr
                WHERE
                    pr.doctor_id = d.id
                    AND (
                        time_window = 'all_time'
                        OR (time_window = 'year'      AND pr.start_date >= (CURRENT_DATE - INTERVAL '1 year'))
                        OR (time_window = '6_months'  AND pr.start_date >= (CURRENT_DATE - INTERVAL '6 months'))
                        OR (time_window = '3_months'  AND pr.start_date >= (CURRENT_DATE - INTERVAL '3 months'))
                        OR (time_window = '1_month'   AND pr.start_date >= (CURRENT_DATE - INTERVAL '1 month'))
                    )
            )::INT AS prescription_count
        FROM
            doctor d;
END;
$$ LANGUAGE plpgsql;
