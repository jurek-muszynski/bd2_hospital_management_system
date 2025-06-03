// src/components/DoctorCard.jsx
import "../../styles/DoctorCard.css"; // Import your CSS styles

const DoctorCard = ({ doctor }) => {
  return (
    <div className="doctor-card">
      <div className="doctor-header">
        <span className="doctor-name">
          {doctor.firstName} {doctor.lastName}
        </span>
        <span className="doctor-role">({doctor.role})</span>
      </div>
      <div className="doctor-specialization">
        <b>Specjalizacja:</b> {doctor.specialization}
      </div>
      <div className="doctor-section">
        <div><b>Data urodzenia:</b> {doctor.dateOfBirth || "brak"}</div>
        <div><b>Płeć:</b> {doctor.gender === "F" ? "Kobieta" : doctor.gender === "M" ? "Mężczyzna" : doctor.gender || "brak"}</div>
      </div>
      <div className="doctor-section">
        <div><b>Adres:</b> {doctor.address || "brak"}</div>
        <div><b>Email:</b> {doctor.email}</div>
        <div><b>Telefon:</b> {doctor.mobile}</div>
      </div>
      <div className="doctor-section">
        <b>Oddział:</b> {doctor.departmentInfo?.name || "brak"}
        {doctor.departmentInfo?.headDoctorInfo && (
          <div className="doctor-head">
            <i>Ordynator:</i>{" "}
            {doctor.departmentInfo.headDoctorInfo.firstName}{" "}
            {doctor.departmentInfo.headDoctorInfo.lastName}
          </div>
        )}
      </div>
    </div>
  );
};

export default DoctorCard;
