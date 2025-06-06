package bd2.backend.doctor;

import bd2.backend.shift.AvailableShiftDTO;

public class DoctorWithShiftDTO {
    private Doctor doctor;
    private AvailableShiftDTO shift;

    public DoctorWithShiftDTO(Doctor doctor, AvailableShiftDTO shift) {
        this.doctor = doctor;
        this.shift = shift;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public AvailableShiftDTO getShift() {
        return shift;
    }

    public void setShift(AvailableShiftDTO shift) {
        this.shift = shift;
    }
}