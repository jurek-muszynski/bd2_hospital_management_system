import axios from 'axios';

const API_URL = 'http://localhost:8080/api/doctor-reports';

export const DoctorReportService = {
    getDoctorActivityReport: async (timeWindow) => {
        try {
            const response = await axios.get(`${API_URL}/activity?timeWindow=${timeWindow}`);
            return response.data;
        } catch (error) {
            console.error('Error fetching doctor activity report:', error);
            throw error;
        }
    },

    getDoctorProfitReport: async (timeWindow) => {
        try {
            const response = await axios.get(`${API_URL}/profit?timeWindow=${timeWindow}`);
            return response.data;
        } catch (error) {
            console.error('Error fetching doctor profit report:', error);
            throw error;
        }
    }
};