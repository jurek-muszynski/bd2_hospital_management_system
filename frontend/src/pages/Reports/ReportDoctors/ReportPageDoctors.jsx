import React from 'react';
import { Link } from 'react-router-dom';
import '../../../styles/ReportsSelectionPage.css';

const DoctorReports = () => (
  <div className="reports-container">
    <h2 className="reports-title">Dostępne raporty:</h2>
    <div className="report-buttons-container">
      <Link to="/reports/doctors/profits" className="report-button">Generowane przychody</Link>
      <Link to="/reports/doctors/activity" className="report-button">Aktywności</Link>
    </div>
  </div>
);

export default DoctorReports;