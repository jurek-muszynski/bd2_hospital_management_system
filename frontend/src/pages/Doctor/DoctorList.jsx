// src/pages/DoctorList.jsx
import React, { useEffect, useState } from "react";
import DoctorCard from "../../components/Doctor/DoctorCard";
import DoctorService from "../../api/DoctorService";
import "../../styles/DoctorList.css"; // Import your CSS styles
import "../../styles/index.css"

const DoctorList = () => {
  const [doctors, setDoctors] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    DoctorService.getAllDoctors()
      .then((data) => {
        console.log("data:" + data);
        setDoctors(data);
        setLoading(false);
      })
      .catch((err) => {
        console.error(err);
        setError("Nie udało się pobrać listy lekarzy");
        setLoading(false);
      });
  }, []);

  if (loading) {
    return <div className="message loading">Ładowanie lekarzy…</div>;
  }

  if (error) {
    return <div className="message error">{error}</div>;
  }

  return (
    <div className="container">
      <h1 className="doctor-list-title">Lista lekarzy</h1>
      <div className="card-grid">
        {doctors.length > 0 ? (
          doctors.map((doctor) => (
            <DoctorCard key={doctor.id} doctor={doctor} />
          ))
        ) : (
          <div className="message no-doctors">Brak dostępnych lekarzy</div>
        )}
      </div>
    </div>
  );
};

export default DoctorList;
