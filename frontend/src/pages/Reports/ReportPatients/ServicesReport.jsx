import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { PatientReportService } from '../../../api/PatientReportService';
import {
    Table,
    TableBody,
    TableCell,
    TableContainer,
    TableHead,
    TableRow,
    Paper,
    Button,
    Typography,
    Box
} from '@mui/material';
import '../../../styles/ReportsSelectionPage.css';

const ServicesReport = () => {
    const [timeWindow, setTimeWindow] = useState('all_time');
    const [servicesData, setServicesData] = useState([]);
    const [setLoading] = useState(false);
    const [sortConfig, setSortConfig] = useState({ key: null, direction: 'asc' });
    const navigate = useNavigate();

    const fetchData = async () => {
        setLoading(true);
        try {
            const data = await PatientReportService.getPatientServicesReport(timeWindow);
            setServicesData(data);
        } catch (error) {
            console.error('Error fetching services data:', error);
        }
        setLoading(false);
    };

    useEffect(() => {
        fetchData();
    }, [timeWindow]); // eslint-disable-line react-hooks/exhaustive-deps

    const handleSort = (key) => {
        let direction = 'asc';
        if (sortConfig.key === key && sortConfig.direction === 'asc') {
            direction = 'desc';
        }
        setSortConfig({ key, direction });

        const sortedData = [...servicesData].sort((a, b) => {
            if (a[key] < b[key]) {
                return direction === 'asc' ? -1 : 1;
            }
            if (a[key] > b[key]) {
                return direction === 'asc' ? 1 : -1;
            }
            return 0;
        });

        setServicesData(sortedData);
    };

    const getSortIcon = (columnKey) => {
        if (sortConfig.key !== columnKey) return ''; //'↕';
        return sortConfig.direction === 'asc' ? '↑' : '↓';
    };

    const getHeaderClassName = (columnKey) => {
        return `table-header ${sortConfig.key === columnKey ? 'table-header-sorted' : ''}`;
    };

    return (
        <div className="reports-container">
            <button className="report-back-button" onClick={() => navigate('/reports')}>&larr; Powrót</button>
            <h2 className="reports-title">Usługi, z których korzystają pacjenci</h2>

            <div className="time-frame-buttons-container">
                <button
                    className={`time-frame-button${timeWindow === 'all_time' ? ' active' : ''}`}
                    onClick={() => setTimeWindow('all_time')}
                >
                    cała historia
                </button>
                <button
                    className={`time-frame-button${timeWindow === 'year' ? ' active' : ''}`}
                    onClick={() => setTimeWindow('year')}
                >
                    ostatni rok
                </button>
                <button
                    className={`time-frame-button${timeWindow === '6_months' ? ' active' : ''}`}
                    onClick={() => setTimeWindow('6_months')}
                >
                    ostatnie 6 miesięcy
                </button>
                <button
                    className={`time-frame-button${timeWindow === '3_months' ? ' active' : ''}`}
                    onClick={() => setTimeWindow('3_months')}
                >
                    ostatnie 3 miesiące
                </button>
                <button
                    className={`time-frame-button${timeWindow === '1_month' ? ' active' : ''}`}
                    onClick={() => setTimeWindow('1_month')}
                >
                    ostatni miesiąc
                </button>
            </div>

            <TableContainer component={Paper} sx={{ mt: 3 }}>
                <Table>
                    <TableHead>
                        <TableRow>
                            <TableCell
                                align="center"
                                onClick={() => handleSort('patientId')}
                                className={getHeaderClassName('patientId')}
                            >
                                ID Pacjenta {getSortIcon('patientId')}
                            </TableCell>
                            <TableCell
                                align="center"
                                onClick={() => handleSort('firstName')}
                                className={getHeaderClassName('firstName')}
                            >
                                Imię {getSortIcon('firstName')}
                            </TableCell>
                            <TableCell
                                align="center"
                                onClick={() => handleSort('lastName')}
                                className={getHeaderClassName('lastName')}
                            >
                                Nazwisko {getSortIcon('lastName')}
                            </TableCell>
                            <TableCell
                                align="center"
                                onClick={() => handleSort('appointment_count')}
                                className={getHeaderClassName('appointment_count')}
                            >
                                Wizyty {getSortIcon('appointment_count')}
                            </TableCell>
                            <TableCell
                                align="center"
                                onClick={() => handleSort('diagnosis_count')}
                                className={getHeaderClassName('diagnosis_count')}
                            >
                                Diagnozy {getSortIcon('diagnosis_count')}
                            </TableCell>
                            <TableCell
                                align="center"
                                onClick={() => handleSort('lab_test_count')}
                                className={getHeaderClassName('lab_test_count')}
                            >
                                Testy {getSortIcon('lab_test_count')}
                            </TableCell>
                            <TableCell
                                align="center"
                                onClick={() => handleSort('prescription_count')}
                                className={getHeaderClassName('prescription_count')}
                            >
                                Recepty {getSortIcon('prescription_count')}
                            </TableCell>
                            <TableCell
                                align="center"
                                onClick={() => handleSort('procedure_count')}
                                className={getHeaderClassName('procedure_count')}
                            >
                                Zabiegi {getSortIcon('procedure_count')}
                            </TableCell>
                        </TableRow>
                    </TableHead>
                    <TableBody>
                        {servicesData.map((row) => (
                            <TableRow key={row.patientId}>
                                <TableCell align="center">{row.patientId}</TableCell>
                                <TableCell align="center">{row.firstName}</TableCell>
                                <TableCell align="center">{row.lastName}</TableCell>
                                <TableCell align="center">{row.appointment_count}</TableCell>
                                <TableCell align="center">{row.diagnosis_count}</TableCell>
                                <TableCell align="center">{row.lab_test_count}</TableCell>
                                <TableCell align="center">{row.prescription_count}</TableCell>
                                <TableCell align="center">{row.procedure_count}</TableCell>
                            </TableRow>
                        ))}
                    </TableBody>
                </Table>
            </TableContainer>
        </div>
    );
};

export default ServicesReport;


// import React, { useState } from 'react';
// import { useNavigate } from 'react-router-dom';
// import '../../../styles/ReportsSelectionPage.css';

// const timeFrames = [
//   { label: 'cała historia', value: 'all_time' },
//   { label: 'ostatni rok', value: 'year' },
//   { label: 'ostatnie 6 miesięcy', value: '6_months' },
//   { label: 'ostatnie 3 miesiące', value: '3_months' },
//   { label: 'ostatni miesiąc', value: '1_month' },
// ];

// const ServicesReport = () => {
//   const [active, setActive] = useState('all_time');
//   const navigate = useNavigate();

//   return (
//     <div className="reports-container">
//       <button className="report-back-button" onClick={() => navigate('/reports')}>&larr; Powrót</button>
//       <h2 className="reports-title">Usługi, z których korzystają pacjenci</h2>
//       <div className="time-frame-buttons-container">
//         {timeFrames.map(({ label, value }) => (
//           <button
//             key={value}
//             className={`time-frame-button${active === value ? ' active' : ''}`}
//             onClick={() => setActive(value)}
//             type="button"
//           >
//             {label}
//           </button>
//         ))}
//       </div>
//     </div>
//   );
// };

// export default ServicesReport;