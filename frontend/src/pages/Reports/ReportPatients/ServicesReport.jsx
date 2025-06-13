import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import '../../../styles/ReportsSelectionPage.css';

const timeFrames = [
  { label: 'cała historia', value: 'all_time' },
  { label: 'ostatni rok', value: 'year' },
  { label: 'ostatnie 6 miesięcy', value: '6_months' },
  { label: 'ostatnie 3 miesiące', value: '3_months' },
  { label: 'ostatni miesiąc', value: '1_month' },
];

const ServicesReport = () => {
  const [active, setActive] = useState('all_time');
  const navigate = useNavigate();

  return (
    <div className="reports-container">
      <button className="report-back-button" onClick={() => navigate('/reports')}>&larr; Powrót</button>
      <h2 className="reports-title">Usługi, z których korzystają pacjenci</h2>
      <div className="time-frame-buttons-container">
        {timeFrames.map(({ label, value }) => (
          <button
            key={value}
            className={`time-frame-button${active === value ? ' active' : ''}`}
            onClick={() => setActive(value)}
            type="button"
          >
            {label}
          </button>
        ))}
      </div>
    </div>
  );
};

export default ServicesReport;