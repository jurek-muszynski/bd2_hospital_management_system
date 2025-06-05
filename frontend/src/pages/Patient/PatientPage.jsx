import React, { useState } from "react";
import PatientList from "./PatientList";
import PatientForm from "./PatientForm";
import "../../styles/PatientPage.css"; // Import your CSS styles

const PatientPage = () => {
  const [activeTab, setActiveTab] = useState("list");

  return (
    <div className="patient-page-container">
      <div className="patient-tabs">
        <button
          className={activeTab === "list" ? "active" : ""}
          onClick={() => setActiveTab("list")}
        >
          Lista pacjentów
        </button>
        <button
          className={activeTab === "form" ? "active" : ""}
          onClick={() => setActiveTab("form")}
        >
          Dodaj pacjenta
        </button>
      </div>

      <div className="patient-tab-content">
        {activeTab === "list" && <PatientList />}
        {activeTab === "form" && <PatientForm onAddSuccess={() => setActiveTab("list")} />}
      </div>
    </div>
  );
};

export default PatientPage;
