// src/api/DepartmentService.js
import axios from "axios";
const API_URL = "/api/departments";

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
