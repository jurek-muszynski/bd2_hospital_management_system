import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import '../../../styles/ReportsSelectionPage.css';

const timeFrames = [
  { label: 'ostatni miesiąć', value: 'month' },
  { label: 'ostatnie 3 miesiące', value: '3months' },
  { label: 'ostatnie 6 miesięcy', value: '6months' },
  { label: 'ostatni rok', value: 'year' },
  { label: 'cała historia', value: 'all' },
];

const ActivityReport = () => {
  const [active, setActive] = useState('all');
  const navigate = useNavigate();

  return (
    <div className="reports-container">
      <button className="report-back-button" onClick={() => navigate('/reports')}>&larr; Powrót</button>
      <h2 className="reports-title">Aktywność lekarzy</h2>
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

export default ActivityReport;