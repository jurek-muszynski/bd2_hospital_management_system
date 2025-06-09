import React, { useState, useEffect } from "react";
import AppointmentService from "../../api/AppointmentService";
import DoctorService from "../../api/DoctorService";
import PatientService from "../../api/PatientService";
import "../../styles/AppointmentForm.css";

const initialState = {
  reason: "",
  status: "",
  appointmentDate: "",
  doctorId: "",
  patientId: "",
  medicalHistoryId: "",
};

const AppointmentForm = ({ onAddSuccess }) => {
  const [form, setForm] = useState(initialState);
  const [doctors, setDoctors] = useState([]);
  const [patients, setPatients] = useState([]);
  const [error, setError] = useState(null);
  const [success, setSuccess] = useState(false);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    DoctorService.getAllDoctors()
        .then(setDoctors)
        .catch(() => setError("Nie udało się pobrać listy lekarzy."));
  }, []);

  useEffect(() => {
    PatientService.getAllPatients()
        .then(setPatients)
        .catch(() => setError("Nie udało się pobrać listy pacjentów."));
  }, []);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setForm({ ...form, [name]: value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    setError(null);
    setSuccess(false);
    setLoading(true);

    const payload = {
      reason: form.reason,
      status: form.status,
      appointmentDate: form.appointmentDate,
      doctorId: parseInt(form.doctorId),
      patientId: parseInt(form.patientId),
      medicalHistoryId: form.medicalHistoryId ? parseInt(form.medicalHistoryId) : null,
    };

    AppointmentService.createAppointment(payload)
        .then(() => {
          setSuccess(true);
          setForm(initialState);
          setLoading(false);
          if (onAddSuccess) onAddSuccess();
        })
        .catch(() => {
          setError("Nie udało się dodać wizyty.");
          setLoading(false);
        });
  };

  return (
      <form className="appointment-form" onSubmit={handleSubmit} autoComplete="off">
        <h2>Dodaj wizytę</h2>
        <div className="form-grid">
          <div>
            <label htmlFor="reason">Powód wizyty*</label>
            <input
                id="reason"
                name="reason"
                value={form.reason}
                onChange={handleChange}
                required
            />
          </div>

          <div>
            <label htmlFor="status">Status*</label>
            <select
                id="status"
                name="status"
                value={form.status}
                onChange={handleChange}
                required
            >
              <option value="">-- wybierz status --</option>
              <option value="P">Planowana</option>
              <option value="C">Zakończona</option>
              <option value="X">Anulowana</option>
            </select>
          </div>

          <div>
            <label htmlFor="appointmentDate">Data wizyty*</label>
            <input
                id="appointmentDate"
                name="appointmentDate"
                type="date"
                value={form.appointmentDate}
                onChange={handleChange}
                required
            />
          </div>

          <div>
            <label htmlFor="doctorId">Lekarz*</label>
            <select
                id="doctorId"
                name="doctorId"
                value={form.doctorId}
                onChange={handleChange}
                required
            >
              <option value="">-- wybierz lekarza --</option>
              {doctors.map((doc) => (
                  <option key={doc.id} value={doc.id}>
                    {doc.firstName} {doc.lastName}
                  </option>
              ))}
            </select>
          </div>

          <div>
            <label htmlFor="patientId">Pacjent*</label>
            <select
                id="patientId"
                name="patientId"
                value={form.patientId}
                onChange={handleChange}
                required
            >
              <option value="">-- wybierz pacjenta --</option>
              {patients.map((pat) => (
                  <option key={pat.id} value={pat.id}>
                    {pat.firstName} {pat.lastName}
                  </option>
              ))}
            </select>
          </div>
        </div>

        <div className="appointment-form-buttons">
          <button type="submit" disabled={loading}>
            {loading ? "Dodawanie..." : "Dodaj wizytę"}
          </button>
          <button
              type="button"
              className="secondary"
              onClick={() => setForm(initialState)}
              disabled={loading}
          >
            Wyczyść
          </button>
        </div>

        {error && <div className="form-error">{error}</div>}
        {success && <div className="form-success">Wizyta została dodana!</div>}
      </form>
  );
};

export default AppointmentForm;
