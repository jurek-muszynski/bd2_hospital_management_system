import React, { useState, useEffect } from 'react';
import PatientReports from './ReportPatients/ReportPagePatients';
import DoctorReports from './ReportDoctors/ReportPageDoctors';
import "../../styles/DoctorPage.css"; // Reusing the DoctorPage CSS for now
import { useLocation } from 'react-router-dom';

const ReportsPage = () => {
  const location = useLocation();
  const initialTab = location.pathname.includes('doctors') ? 'doctors' : 'patients';
  const [activeTab, setActiveTab] = useState(() => localStorage.getItem('reportsActiveTab') || 'patients');

  useEffect(() => {
    localStorage.setItem('reportsActiveTab', activeTab);
  }, [activeTab]);

  return (
    <div className="doctor-page-container"> {/* Reusing container class for now */}
      <div className="doctor-tabs"> {/* Reusing tabs class for now */}
        <button
          className={activeTab === "patients" ? "active" : ""}
          onClick={() => setActiveTab("patients")}
        >
          Pacjenci
        </button>
        <button
          className={activeTab === "doctors" ? "active" : ""}
          onClick={() => setActiveTab("doctors")}
        >
          Lekarze
        </button>
      </div>

      <div className="doctor-tab-content"> {/* Reusing tab content class for now */}
        {activeTab === "patients" && <PatientReports />}
        {activeTab === "doctors" && <DoctorReports />}
      </div>
    </div>
  );
};

export default ReportsPage;