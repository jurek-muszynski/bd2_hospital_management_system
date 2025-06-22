// src/App.jsx
import React from "react";
import { BrowserRouter, Routes, Route, Link } from "react-router-dom";
import DoctorPage from "./pages/Doctor/DoctorPage";
import AppointmentPage from "./pages/Appointment/AppointmentPage";
import PatientPage from "./pages/Patient/PatientPage";
import Home from "./pages/Home/Home";
import ReportsPage from "./pages/Reports/ReportsPage";

import ReportsPatients from "./pages/Reports/ReportPatients/ReportPagePatients";
import ReportsDoctors from "./pages/Reports/ReportDoctors/ReportPageDoctors";
import BillsReport from "./pages/Reports/ReportPatients/BillsReport";
import ServicesReport from "./pages/Reports/ReportPatients/ServicesReport";
import ProfitsReport from "./pages/Reports/ReportDoctors/ProfitsReport";
import ActivityReport from "./pages/Reports/ReportDoctors/ActivityReport";

import "./styles/index.css"; // Import your global styles

const App = () => (
  <BrowserRouter basename="/app">
    <nav className="navbar">
      <Link to="/" className="navbar-brand">🏥 Szpital im. dr AI</Link>
      <div className="navbar-links">
        <Link to="/doctors">Lekarze</Link>
        <Link to="/patients">Pacjenci</Link>
        <Link to="/appointments">Wizyty</Link>
        <Link to="/reports">Raporty</Link>
      </div>
    </nav>
    <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/doctors" element={<DoctorPage />} />
      <Route path="/patients" element={<PatientPage />} />
      <Route path="/appointments" element={<AppointmentPage />} />
      <Route path="/reports" element={<ReportsPage />} />
      <Route path="/reports/patients" element={<ReportsPatients />} />
      <Route path="/reports/doctors" element={<ReportsDoctors />} />
      <Route path="/reports/patients/bills" element={<BillsReport />} />
      <Route path="/reports/patients/services" element={<ServicesReport />} />
      <Route path="/reports/doctors/profits" element={<ProfitsReport />} />
      <Route path="/reports/doctors/activity" element={<ActivityReport />} />
    </Routes>
  </BrowserRouter>
);

export default App;
