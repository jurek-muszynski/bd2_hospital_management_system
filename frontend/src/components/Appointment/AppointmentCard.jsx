// src/components/DoctorCard.jsx
import "../../styles/AppointmentCard.css"; // Import your CSS styles

const AppointmentCard = ({ appointment }) => {
    const { doctor, patient } = appointment;

    return (
        <div className="appointment-card">
            <div className="appointment-header">
                <span className="appointment-reason">{appointment.reason}</span>{" "}
                <span className="appointment-date">({appointment.appointmentDate})</span>
            </div>

            <div className="appointment-status">
                <b>Status:</b> {appointment.status == "P" ? "Planowana" : appointment.status == "Z" ? "Zakończona" : appointment.status == "A" ? "Anulowana" : "Nieznany"}
            </div>

            <div className="appointment-doctor">
                <div>
                    <b>Doktor:</b> {doctor.firstName} {doctor.lastName}
                </div>
            </div>

            <div className="appointment-patient">
                <div>
                    <b>Imię i nazwisko:</b> {patient.firstName} {patient.lastName}
                </div>
                <div>
                    <b>Data urodzenia:</b> {patient.dateOfBirth}
                </div>
                <div>
                    <b>Płeć:</b> {patient.gender === "F" ? "Kobieta" : patient.gender === "M" ? "Mężczyzna" : patient.gender || "brak"}
                </div>
                <div>
                    <b>Email:</b> {patient.email}
                </div>
                <div>
                    <b>Telefon:</b> {patient.mobile}
                </div>
            </div>
        </div>
    );
};

export default AppointmentCard;

