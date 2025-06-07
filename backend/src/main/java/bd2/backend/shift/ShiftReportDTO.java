package bd2.backend.shift;

public class ShiftReportDTO {
    private String firstName;
    private String lastName;
    private Float timeLeft;

    public ShiftReportDTO() {}

    public ShiftReportDTO(String firstName, String lastName, Float timeLeft) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.timeLeft = timeLeft;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Float getTimeLeft() {
        return timeLeft;
    }

    public void setTimeLeft(Float timeLeft) {
        this.timeLeft = timeLeft;
    }

    @Override
    public String toString() {
        return "ShiftReportDTO{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", timeLeft=" + timeLeft +
                '}';
    }
}

