// src/pages/DoctorList.jsx
import React, { useEffect, useState } from "react";
import AppointmentCard from "../../components/Appointment/AppointmentCard";
import AppointmentService from "../../api/AppointmentService";
import "../../styles/AppointmentList.css"; // Import your CSS styles
import "../../styles/index.css"

const AppointmentList = () => {
  const [appointments, setAppointments] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    AppointmentService.getAllAppointments()
      .then((data) => {
        console.log("data:" + data);
        setAppointments(data);
        setLoading(false);
      })
      .catch((err) => {
        console.error(err);
        setError("Nie udało się pobrać listy wizyt");
        setLoading(false);
      });
  }, []);

  if (loading) {
    return <div className="message loading">Ładowanie wizyt…</div>;
  }

  if (error) {
    return <div className="message error">{error}</div>;
  }

  return (
    <div className="container">
      <h1 className="appointment-list-title">Lista Wizyt</h1>
      <div className="card-grid">
        {appointments.length > 0 ? (
          appointments.map((appointment) => (
            <AppointmentCard key={appointment.id} appointment={appointment} />
          ))
        ) : (
          <div className="message no-appointments">Brak wizyt</div>
        )}
      </div>
    </div>
  );
};

export default AppointmentList;
