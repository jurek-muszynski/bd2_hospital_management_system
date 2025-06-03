import React from "react";
import { BrowserRouter, Routes, Route, Link } from "react-router-dom";
import DoctorList from "./pages/DoctorList";
import Home from "./pages/Home";
import "./App.css";

const App = () => {
  return (
    <BrowserRouter>
      <nav className="navbar">
        <Link to="/" className="navbar-brand">🏥 Szpital im. dr AI</Link>
        <div className="navbar-links">
          <Link to="/doctors">Lekarze</Link>
          {/* Przyszłościowo: <Link to="/patients">Pacjenci</Link> itd. */}
        </div>
      </nav>
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/doctors" element={<DoctorList />} />
      </Routes>
    </BrowserRouter>
  );
};

export default App;
