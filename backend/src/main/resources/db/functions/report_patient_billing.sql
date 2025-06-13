CREATE OR REPLACE FUNCTION report_patient_billing(time_window TEXT)
RETURNS TABLE (
    patient_id INT,
    first_name TEXT,
    last_name TEXT,
    billing NUMERIC
)
AS $$
BEGIN
    RETURN QUERY
        SELECT
            tb.patient_id::INT as patient_id,
            COALESCE(p.first_name, 'no_patient_name')::TEXT AS first_name,
            COALESCE(p.last_name,  'no_patient_surname')::TEXT AS last_name,
            tb.total_billing::NUMERIC as billing
        FROM (
            SELECT
                b.patient_id,
                SUM(b.total_amount) AS total_billing
            FROM
                billing b
            WHERE
                (
                    time_window = 'all_time'
                    OR (time_window = 'year'     AND b.date_issued >= (CURRENT_DATE - INTERVAL '1 year'))
                    OR (time_window = '6_months' AND b.date_issued >= (CURRENT_DATE - INTERVAL '6 months'))
                    OR (time_window = '3_months' AND b.date_issued >= (CURRENT_DATE - INTERVAL '3 months'))
                    OR (time_window = '1_month'  AND b.date_issued >= (CURRENT_DATE - INTERVAL '1 month'))
                )
            GROUP BY
                b.patient_id
        ) AS tb
        LEFT JOIN
            patient p
            ON tb.patient_id = p.id;
END;
$$ LANGUAGE plpgsql;
