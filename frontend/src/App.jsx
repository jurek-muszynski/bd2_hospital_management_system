// src/App.jsx
import React from "react";
import { BrowserRouter, Routes, Route, Link } from "react-router-dom";
import DoctorPage from "./pages/Doctor/DoctorPage";
import AppointmentPage from "./pages/Appointment/AppointmentPage";
import PatientPage from "./pages/Patient/PatientPage";
import Home from "./pages/Home/Home";
import "./styles/index.css"; // Import your global styles

const App = () => (
  <BrowserRouter>
    <nav className="navbar">
      <Link to="/" className="navbar-brand">🏥 Szpital im. dr AI</Link>
      <div className="navbar-links">
        <Link to="/doctors">Lekarze</Link>
          <Link to="/appointments">Wizyty</Link>
          <Link to="/patients">Pacjenci</Link>
      </div>
    </nav>
    <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/doctors" element={<DoctorPage />} />
        <Route path="/appointments" element={<AppointmentPage />} />
        <Route path="/patients" element={<PatientPage />} />
    </Routes>
  </BrowserRouter>
);

export default App;
