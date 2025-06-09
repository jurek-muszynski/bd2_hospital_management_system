// src/pages/PatientList.jsx
import React, { useEffect, useState } from "react";
import PatientCard from "../../components/Patient/PatientCard";
import PatientService from "../../api/PatientService";
import "../../styles/PatientList.css"; // Import your CSS styles
import "../../styles/index.css"

const PatientList = () => {
  const [patients, setPatients] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    PatientService.getAllPatients()
      .then((data) => {
        console.log("data:" + data);
        setPatients(data);
        setLoading(false);
      })
      .catch((err) => {
        console.error(err);
        setError("Nie udało się pobrać listy pacjentów");
        setLoading(false);
      });
  }, []);

  if (loading) {
    return <div className="message loading">Ładowanie pacjentów…</div>;
  }

  if (error) {
    return <div className="message error">{error}</div>;
  }

  return (
    <div className="container">
      <h1 className="patient-list-title">Lista pacjentów</h1>
      <div className="card-grid">
        {patients.length > 0 ? (
          patients.map((patient) => (
            <PatientCard key={patient.id} patient={patient} />
          ))
        ) : (
          <div className="message no-patients">Brak dostępnych pacjentów</div>
        )}
      </div>
    </div>
  );
};

export default PatientList;
