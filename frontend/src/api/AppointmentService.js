// src/api/DoctorService.js
import axios from "axios";

const BASE_URL = "http://localhost:8080";
const API_URL = BASE_URL + "/api/appointment";

const AppointmentService = {
  getAllAppointments: () => {
    return axios
      .get(`${API_URL}/all`)
      .then((response) => response.data);
  },

  getAppointmentById: (id) => {
    return axios
      .get(`${API_URL}/get/${id}`)
      .then((response) => response.data);
  },

  createAppointment: (appointmentData) => {
    return axios
      .post(`${API_URL}/add`, appointmentData)
      .then((response) => response.data);
  },

  updateAppointment: (id, appointmentData) => {
    return axios
      .put(`${API_URL}/update/${id}`, appointmentData)
      .then((response) => response.data);
  },

  deleteAppointment: (id) => {
    return axios
      .delete(`${API_URL}/delete/${id}`)
      .then((response) => response.data);
  },
};

export default AppointmentService;
