import React, { useState, useEffect } from "react";
import PatientService from "../../api/PatientService";
import "../../styles/PatientForm.css";

const initialState = {
  firstName: "",
  lastName: "",
  dateOfBirth: "",
  gender: "",
  email: "",
  mobile: "",
  address: "",
  role: "Patient",
};

const PatientForm = ({ onAddSuccess }) => {
  const [form, setForm] = useState(initialState);
  const [error, setError] = useState(null);
  const [success, setSuccess] = useState(false);
  const [loading, setLoading] = useState(false);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setForm({ ...form, [name]: value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    setError(null);
    setSuccess(false);
    setLoading(true);

    // dateOfBirth wysyłamy w formacie 'YYYY-MM-DD'
    // departmentId jako liczba, jeśli nie jest pusta
    const payload = {
      ...form,
      dateOfBirth: form.dateOfBirth || null,
    };

    PatientService.createPatient(payload)
      .then(() => {
        setSuccess(true);
        setForm(initialState);
        setLoading(false);
        if (onAddSuccess) onAddSuccess();
      })
      .catch(() => {
        setError("Nie udało się dodać pacjenta.");
        setLoading(false);
      });
  };

  return (
    <form className="patient-form" onSubmit={handleSubmit} autoComplete="off">
      <h2>Dodawanie pacjenta</h2>
      <div className="form-grid">
        <div>
          <label htmlFor="firstName">Imię*</label>
          <input
            id="firstName"
            name="firstName"
            value={form.firstName}
            onChange={handleChange}
            required
          />
        </div>
        <div>
          <label htmlFor="lastName">Nazwisko*</label>
          <input
            id="lastName"
            name="lastName"
            value={form.lastName}
            onChange={handleChange}
            required
          />
        </div>
        <div>
          <label htmlFor="dateOfBirth">Data urodzenia</label>
          <input
            id="dateOfBirth"
            name="dateOfBirth"
            type="date"
            value={form.dateOfBirth}
            onChange={handleChange}
          />
        </div>
        <div>
          <label>Płeć</label>
          <select
            name="gender"
            value={form.gender}
            onChange={handleChange}
          >
            <option value="">-- wybierz --</option>
            <option value="F">Kobieta</option>
            <option value="M">Mężczyzna</option>
          </select>
        </div>
        <div>
          <label htmlFor="email">Email</label>
          <input
            id="email"
            name="email"
            type="email"
            value={form.email}
            onChange={handleChange}
          />
        </div>
        <div>
          <label htmlFor="mobile">Telefon</label>
          <input
            id="mobile"
            name="mobile"
            value={form.mobile}
            onChange={handleChange}
          />
        </div>
        <div>
          <label>Adres</label>
          <input
            name="address"
            value={form.address}
            onChange={handleChange}
          />
        </div>
      </div>

      <div className="patient-form-buttons">
        <button type="submit" disabled={loading}>
          {loading ? "Dodawanie..." : "Dodaj pacjenta"}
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
      {success && <div className="form-success">Pacjent został dodany!</div>}
    </form>
  );
};

export default PatientForm;
