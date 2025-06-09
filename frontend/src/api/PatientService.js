// src/api/PatientService.js
import axios from "axios";

const BASE_URL = "http://localhost:8080";
const API_URL = BASE_URL + "/api/patients";

const PatientService = {
  getAllPatients: () => {
    return axios
      .get(`${API_URL}/all`)
      .then((response) => response.data);
  },

  getPatientsById: (id) => {
    return axios
      .get(`${API_URL}/get/${id}`)
      .then((response) => response.data);
  },

  createPatient: (doctorData) => {
    return axios
      .post(`${API_URL}/add`, doctorData)
      .then((response) => response.data);
  },

  updatePatient: (id, doctorData) => {
    return axios
      .put(`${API_URL}/update/${id}`, doctorData)
      .then((response) => response.data);
  },

  deletePatient: (id) => {
    return axios
      .delete(`${API_URL}/delete/${id}`)
      .then((response) => response.data);
  },
};

export default PatientService;
