// src/App.jsx
import React from "react";
import { BrowserRouter, Routes, Route, Link } from "react-router-dom";
import DoctorPage from "./pages/Doctor/DoctorPage";
import Home from "./pages/Home/Home";
import "./styles/index.css"; // Import your global styles

const App = () => (
  <BrowserRouter basename="/app">
    <nav className="navbar">
      <Link to="/" className="navbar-brand">🏥 Szpital im. dr AI</Link>
      <div className="navbar-links">
        <Link to="/doctors">Lekarze</Link>
      </div>
    </nav>
    <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/doctors" element={<DoctorPage />} />
    </Routes>
  </BrowserRouter>
);

export default App;
