CREATE OR REPLACE FUNCTION get_available_shifts_for_doctor(
    in_doctor_id BIGINT
)
RETURNS TABLE (
    shift_date DATE,
    time_left REAL
)
AS $$
BEGIN
RETURN QUERY
SELECT
    s.date,
    s.time_left
FROM shift s
WHERE s.doctor_id = in_doctor_id
  AND s.time_left > 0;
END;
$$ LANGUAGE plpgsql;
