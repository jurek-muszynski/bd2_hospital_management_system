import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { DoctorReportService } from '../../../api/DoctorReportService';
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

const ProfitsReport = () => {
    const [timeWindow, setTimeWindow] = useState('all_time');
    const [profitData, setProfitData] = useState([]);
    const [loading, setLoading] = useState(false);
    const navigate = useNavigate();

    const fetchData = async () => {
        setLoading(true);
        try {
            const data = await DoctorReportService.getDoctorProfitReport(timeWindow);
            setProfitData(data);
        } catch (error) {
            console.error('Error fetching profit data:', error);
        }
        setLoading(false);
    };

    useEffect(() => {
        fetchData();
    }, [timeWindow]);

    return (
        <div className="reports-container">
            <button className="report-back-button" onClick={() => navigate('/reports')}>&larr; Powrót</button>
            <h2 className="reports-title">Przychody generowane przez lekarzy</h2>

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
                            <TableCell align="center">ID Lekarza</TableCell>
                            <TableCell align="center">Imię</TableCell>
                            <TableCell align="center">Nazwisko</TableCell>
                            <TableCell align="center">Przychód</TableCell>
                        </TableRow>
                    </TableHead>
                    <TableBody>
                        {profitData.map((row) => (
                            <TableRow key={row.doctorId}>
                                <TableCell align="center">{row.doctorId}</TableCell>
                                <TableCell align="center">{row.firstName}</TableCell>
                                <TableCell align="center">{row.lastName}</TableCell>
                                <TableCell align="center">{row.profit} zł</TableCell>
                            </TableRow>
                        ))}
                    </TableBody>
                </Table>
            </TableContainer>
        </div>
    );
};

export default ProfitsReport;