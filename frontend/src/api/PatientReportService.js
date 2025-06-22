import axios from 'axios';

const API_URL = 'http://localhost:8080/api/patient-reports';

export const PatientReportService = {
    getPatientBillsReport: async (timeWindow) => {
        try {
            const response = await axios.get(`${API_URL}/bills?timeWindow=${timeWindow}`);
            return response.data;
        } catch (error) {
            console.error('Error fetching patient bills report:', error);
            throw error;
        }
    },

    getPatientServicesReport: async (timeWindow) => {
        try {
            const response = await axios.get(`${API_URL}/services?timeWindow=${timeWindow}`);
            return response.data;
        } catch (error) {
            console.error('Error fetching patient services report:', error);
            throw error;
        }
    }
};