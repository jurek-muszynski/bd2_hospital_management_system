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

const ActivityReport = () => {
    const [timeWindow, setTimeWindow] = useState('all_time');
    const [activityData, setActivityData] = useState([]);
    const [setLoading] = useState(false);
    const [sortConfig, setSortConfig] = useState({ key: null, direction: 'asc' });
    const navigate = useNavigate();

    const fetchData = async () => {
        setLoading(true);
        try {
            const data = await DoctorReportService.getDoctorActivityReport(timeWindow);
            setActivityData(data);
        } catch (error) {
            console.error('Error fetching activity data:', error);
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

        const sortedData = [...activityData].sort((a, b) => {
            if (a[key] < b[key]) {
                return direction === 'asc' ? -1 : 1;
            }
            if (a[key] > b[key]) {
                return direction === 'asc' ? 1 : -1;
            }
            return 0;
        });

        setActivityData(sortedData);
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
            <h2 className="reports-title">Aktywności lekarzy</h2>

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
                                onClick={() => handleSort('doctorId')}
                                className={getHeaderClassName('doctorId')}
                            >
                                ID Lekarza {getSortIcon('doctorId')}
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
                                onClick={() => handleSort('appointmentCount')}
                                className={getHeaderClassName('appointmentCount')}
                            >
                                Wizyty {getSortIcon('appointmentCount')}
                            </TableCell>
                            <TableCell
                                align="center"
                                onClick={() => handleSort('procedureCount')}
                                className={getHeaderClassName('procedureCount')}
                            >
                                Zabiegi {getSortIcon('procedureCount')}
                            </TableCell>
                            <TableCell
                                align="center"
                                onClick={() => handleSort('prescriptionCount')}
                                className={getHeaderClassName('prescriptionCount')}
                            >
                                Recepty {getSortIcon('prescriptionCount')}
                            </TableCell>
                        </TableRow>
                    </TableHead>
                    <TableBody>
                        {activityData.map((row) => (
                            <TableRow key={row.doctorId}>
                                <TableCell align="center">{row.doctorId}</TableCell>
                                <TableCell align="center">{row.firstName}</TableCell>
                                <TableCell align="center">{row.lastName}</TableCell>
                                <TableCell align="center">{row.appointmentCount}</TableCell>
                                <TableCell align="center">{row.procedureCount}</TableCell>
                                <TableCell align="center">{row.prescriptionCount}</TableCell>
                            </TableRow>
                        ))}
                    </TableBody>
                </Table>
            </TableContainer>
        </div>
    );
};

export default ActivityReport;