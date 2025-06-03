import { render, screen } from "@testing-library/react";
import DoctorCard from "../../components/Doctor/DoctorCard";

const doctor = {
  id: 1,
  firstName: "Anna",
  lastName: "Kowalska",
  specialization: "Kardiologia",
  email: "anna.kowalska@example.com",
  mobile: "+48123456789",
  role: "Doctor",
  dateOfBirth: "1980-01-01",
  gender: "F",
  address: "ul. Zdrowa 1",
  departmentInfo: {
    name: "Kardiologia",
    headDoctorInfo: {
      firstName: "Jan",
      lastName: "Nowak"
    }
  }
};

test("wyświetla dane lekarza", () => {
  render(<DoctorCard doctor={doctor} />);
  expect(screen.getByText(/Anna Kowalska/)).toBeInTheDocument();
  expect(screen.getByText(/anna.kowalska@example.com/)).toBeInTheDocument();
  expect(screen.getByText(/ul. Zdrowa 1/)).toBeInTheDocument();
  expect(screen.getByText(/Jan Nowak/)).toBeInTheDocument();
});
