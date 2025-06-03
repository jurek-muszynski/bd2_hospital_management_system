import React, { useState, useEffect } from "react";
import DoctorService from "../../api/DoctorService";
import DepartmentService from "../../api/DepartmentService";
import "../../styles/DoctorForm.css";

const initialState = {
  firstName: "",
  lastName: "",
  dateOfBirth: "",
  gender: "",
  email: "",
  mobile: "",
  address: "",
  role: "Doctor",
  specialization: "",
  departmentId: "",
};

const DoctorForm = ({ onAddSuccess }) => {
  const [form, setForm] = useState(initialState);
  const [departments, setDepartments] = useState([]);
  const [error, setError] = useState(null);
  const [success, setSuccess] = useState(false);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    DepartmentService.getAllDepartments()
      .then(setDepartments)
      .catch(() => setError("Nie udało się pobrać oddziałów."));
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

    // dateOfBirth wysyłamy w formacie 'YYYY-MM-DD'
    // departmentId jako liczba, jeśli nie jest pusta
    const payload = {
      ...form,
      departmentId: form.departmentId ? Number(form.departmentId) : null,
      dateOfBirth: form.dateOfBirth || null,
    };

    DoctorService.createDoctor(payload)
      .then(() => {
        setSuccess(true);
        setForm(initialState);
        setLoading(false);
        if (onAddSuccess) onAddSuccess();
      })
      .catch(() => {
        setError("Nie udało się dodać lekarza.");
        setLoading(false);
      });
  };

  return (
    <form className="doctor-form" onSubmit={handleSubmit} autoComplete="off">
      <h2>Dodaj lekarza</h2>
      <div className="form-grid">
        <div>
          <label>Imię*</label>
          <input
            name="firstName"
            value={form.firstName}
            onChange={handleChange}
            required
          />
        </div>
        <div>
          <label>Nazwisko*</label>
          <input
            name="lastName"
            value={form.lastName}
            onChange={handleChange}
            required
          />
        </div>
        <div>
          <label>Data urodzenia</label>
          <input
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
          <label>Email</label>
          <input
            name="email"
            type="email"
            value={form.email}
            onChange={handleChange}
          />
        </div>
        <div>
          <label>Telefon</label>
          <input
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
        <div>
          <label>Specjalizacja*</label>
          <input
            name="specialization"
            value={form.specialization}
            onChange={handleChange}
            required
          />
        </div>
        <div>
          <label>Oddział*</label>
          <select
            name="departmentId"
            value={form.departmentId}
            onChange={handleChange}
            required
          >
            <option value="">-- wybierz oddział --</option>
            {departments.map((dep) => (
              <option key={dep.id} value={dep.id}>
                {dep.name}
              </option>
            ))}
          </select>
        </div>
      </div>

      <div className="doctor-form-buttons">
        <button type="submit" disabled={loading}>
          {loading ? "Dodawanie..." : "Dodaj lekarza"}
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
      {success && <div className="form-success">Lekarz został dodany!</div>}
    </form>
  );
};

export default DoctorForm;
