import React, { useState } from "react";
import AppointmentList from "./AppointmentList";
import AppointmentForm from "./AppointmentForm";
import "../../styles/AppointmentPage.css";

const AppointmentPage = () => {
  const [activeTab, setActiveTab] = useState("list");

  return (
    <div className="appointment-page-container">
      <div className="appointment-tabs">
        <button
          className={activeTab === "list" ? "active" : ""}
          onClick={() => setActiveTab("list")}
        >
          Lista umówionych wizyt
        </button>
        <button
          className={activeTab === "form" ? "active" : ""}
          onClick={() => setActiveTab("form")}
        >
          Dodaj wizytę
        </button>
      </div>

      <div className="appointment-tab-content">
        {activeTab === "list" && <AppointmentList />}
        {activeTab === "form" && <AppointmentForm onAddSuccess={() => setActiveTab("list")} />}
      </div>
    </div>
  );
};

export default AppointmentPage;
