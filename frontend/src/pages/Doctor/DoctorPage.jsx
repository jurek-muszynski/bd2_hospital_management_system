import React, { useState } from "react";
import DoctorList from "./DoctorList";
import DoctorForm from "./DoctorForm";
import "../../styles/DoctorPage.css"; // Import your CSS styles

const DoctorPage = () => {
  const [activeTab, setActiveTab] = useState("list");

  return (
    <div className="doctor-page-container">
      <div className="doctor-tabs">
        <button
          className={activeTab === "list" ? "active" : ""}
          onClick={() => setActiveTab("list")}
        >
          Lista lekarzy
        </button>
        <button
          className={activeTab === "form" ? "active" : ""}
          onClick={() => setActiveTab("form")}
        >
          Dodaj lekarza
        </button>
      </div>

      <div className="doctor-tab-content">
        {activeTab === "list" && <DoctorList />}
        {activeTab === "form" && <DoctorForm onAddSuccess={() => setActiveTab("list")} />}
      </div>
    </div>
  );
};

export default DoctorPage;
