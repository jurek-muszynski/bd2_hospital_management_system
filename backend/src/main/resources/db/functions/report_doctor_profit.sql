CREATE OR REPLACE FUNCTION report_doctor_profit(time_window TEXT)
RETURNS TABLE (
    doctor_id INT,
    first_name TEXT,
    last_name TEXT,
    profit NUMERIC
)
AS $$
BEGIN
    RETURN QUERY
        SELECT
            p.doctor_id::INT AS doctor_id,
            COALESCE(d.first_name, 'no_doctor_name')::TEXT AS first_name,
            COALESCE(d.last_name, 'no_doctor_surname')::TEXT AS last_name,
            COALESCE(p.profit, 0)::NUMERIC AS profit
        FROM
        (
            SELECT
                sp.doctor_id as doctor_id,
                sum(mp.cost) as profit
            FROM
                scheduled_medical_procedures sp
            JOIN
                medical_procedure mp
                ON sp.medical_procedure_id = mp.id
            WHERE
            (
                time_window = 'all_time'
                OR (time_window = 'year'     AND sp.date >= (CURRENT_DATE - INTERVAL '1 year'))
                OR (time_window = '6_months' AND sp.date >= (CURRENT_DATE - INTERVAL '6 months'))
                OR (time_window = '3_months' AND sp.date >= (CURRENT_DATE - INTERVAL '3 months'))
                OR (time_window = '1_month'  AND sp.date >= (CURRENT_DATE - INTERVAL '1 month'))
            )
            GROUP BY
                sp.doctor_id
        ) AS p
        LEFT JOIN
            doctor d
            ON d.id = p.doctor_id;
END;
$$ LANGUAGE plpgsql;
