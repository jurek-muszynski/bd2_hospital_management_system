import React from 'react';
import { Link } from 'react-router-dom';
import '../../../styles/ReportsSelectionPage.css';

const PatientReports = () => (
  <div className="reports-container">
    <h2 className="reports-title">Dostępne raporty:</h2>
    <div className="report-buttons-container">
      <Link to="/reports/patients/bills" className="report-button">Rachunki</Link>
      <Link to="/reports/patients/services" className="report-button">Wykorzystywane usługi</Link>
    </div>
  </div>
);

export default PatientReports;