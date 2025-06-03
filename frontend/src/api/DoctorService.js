// src/api/DoctorService.js
import axios from "axios";

const BASE_URL = "http://localhost:8080";
const API_URL = BASE_URL + "/api/doctors";

const DoctorService = {
  getAllDoctors: () => {
    return axios
      .get(`${API_URL}/all`)
      .then((response) => response.data);
  },

  getDoctorById: (id) => {
    return axios
      .get(`${API_URL}/get/${id}`)
      .then((response) => response.data);
  },

  createDoctor: (doctorData) => {
    return axios
      .post(`${API_URL}/add`, doctorData)
      .then((response) => response.data);
  },

  updateDoctor: (id, doctorData) => {
    return axios
      .put(`${API_URL}/update/${id}`, doctorData)
      .then((response) => response.data);
  },

  deleteDoctor: (id) => {
    return axios
      .delete(`${API_URL}/delete/${id}`)
      .then((response) => response.data);
  },
};

export default DoctorService;
