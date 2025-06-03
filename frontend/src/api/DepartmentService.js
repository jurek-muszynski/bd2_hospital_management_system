// src/api/DepartmentService.js
import axios from "axios";
const BASE_URL = "http://localhost:8080";
const API_URL = BASE_URL + "/api/departments";

const DepartmentService = {
  getAllDepartments: () =>
    axios.get(`${API_URL}/all`).then(res =>
      res.data.map(dep => ({
        id: dep.id,
        name: dep.name
      }))
    ),
};

export default DepartmentService;
