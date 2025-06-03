import { render, screen, waitFor } from "@testing-library/react";
import DoctorList from "../../pages/Doctor/DoctorList";
import DoctorService from "../../api/DoctorService";


vi.mock("../../api/DoctorService");

const doctors = [
  {
    id: 1,
    firstName: "Anna",
    lastName: "Kowalska",
    specialization: "Kardiolog",
    email: "anna.kowalska@example.com",
    mobile: "+48123456789",
    role: "Doctor",
    dateOfBirth: "1980-01-01",
    gender: "F",
    address: "ul. Zdrowa 1",
    departmentInfo: { name: "Kardiologia", headDoctorInfo: { firstName: "Jan", lastName: "Nowak" } }
  }
];

test("wyświetla lekarzy gdy API zwraca dane", async () => {
  DoctorService.getAllDoctors.mockResolvedValue(doctors);

  render(<DoctorList />);
  expect(screen.getByText(/Ładowanie lekarzy/)).toBeInTheDocument();

  expect(await screen.findByText(/Anna Kowalska/)).toBeInTheDocument();
  expect(screen.getByText(/Kardiologia/)).toBeInTheDocument();
});

test("obsługuje pustą listę lekarzy", async () => {
  DoctorService.getAllDoctors.mockResolvedValue([]);
  render(<DoctorList />);
  expect(await screen.findByText(/Brak dostępnych lekarzy/)).toBeInTheDocument();
});

test("obsługuje błąd z API", async () => {
  DoctorService.getAllDoctors.mockRejectedValue(new Error("fail"));
  render(<DoctorList />);
  expect(await screen.findByText(/Nie udało się pobrać listy lekarzy/)).toBeInTheDocument();
});
