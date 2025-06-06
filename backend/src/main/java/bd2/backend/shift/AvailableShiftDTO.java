package bd2.backend.shift;

import java.time.LocalDate;

public class AvailableShiftDTO {
    private LocalDate shiftDate;
    private Float timeLeft;

    public AvailableShiftDTO(LocalDate shiftDate, Float timeLeft) {
        this.shiftDate = shiftDate;
        this.timeLeft = timeLeft;
    }

    public LocalDate getShiftDate() {
        return shiftDate;
    }

    public void setShiftDate(LocalDate shiftDate) {
        this.shiftDate = shiftDate;
    }

    public Float getTimeLeft() {
        return timeLeft;
    }

    public void setTimeLeft(Float timeLeft) {
        this.timeLeft = timeLeft;
    }

    @Override
    public String toString() {
        return "AvailableShiftDTO{" +
                "shiftDate=" + shiftDate +
                ", timeLeft=" + timeLeft +
                '}';
    }
}
