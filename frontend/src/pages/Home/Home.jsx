import React from "react";
import "./../../styles/Home.css"; // Import the CSS file for styling

const Home = () => (
  <div className="home-page">
    <h1 className="hospital-title">Szpital im. dr AI</h1>
    <div className="home-welcome-card">
      Witamy w systemie zarządzania szpitalem.<br />
      Skorzystaj z menu powyżej, aby przejść do listy lekarzy, pacjentów lub oddziałów.
    </div>
  </div>
);

export default Home;