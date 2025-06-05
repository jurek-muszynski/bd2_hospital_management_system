// src/components/PatientCard.jsx
import "../../styles/PatientCard.css"; // Import your CSS styles

const PatientCard = ({ patient }) => {
  return (
    <div className="patient-card">
      <div className="patient-header">
        <span className="patient-name">
          {patient.firstName} {patient.lastName}
        </span>
        <span className="patient-role">({patient.role})</span>
      </div>
      <div className="patient-section">
        <div><b>Data urodzenia:</b> {patient.dateOfBirth || "brak"}</div>
        <div><b>Płeć:</b> {patient.gender === "F" ? "Kobieta" : patient.gender === "M" ? "Mężczyzna" : patient.gender || "brak"}</div>
      </div>
      <div className="patient-section">
        <div><b>Adres:</b> {patient.address || "brak"}</div>
        <div><b>Email:</b> {patient.email}</div>
        <div><b>Telefon:</b> {patient.mobile}</div>
      </div>
    </div>
  );
};

export default PatientCard;
