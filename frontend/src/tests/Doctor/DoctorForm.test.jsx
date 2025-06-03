import { render, screen, fireEvent, waitFor } from "@testing-library/react";
import DoctorForm from "../../pages/Doctor/DoctorForm";
import DoctorService from "../../api/DoctorService";
import DepartmentService from "../../api/DepartmentService";

vi.mock("../../api/DoctorService");
vi.mock("../../api/DepartmentService");

const departments = [
  { id: 1, name: "Kardiologia" },
  { id: 2, name: "Ortopedia" }
];

beforeEach(() => {
  DepartmentService.getAllDepartments.mockResolvedValue(departments);
});

test("renderuje formularz i pozwala dodać lekarza", async () => {
  DoctorService.createDoctor.mockResolvedValue({});
  render(<DoctorForm />);

  expect(await screen.findByText("Kardiologia")).toBeInTheDocument();

  fireEvent.change(screen.getByLabelText(/Imię/), { target: { value: "Anna" } });
  fireEvent.change(screen.getByLabelText(/Nazwisko/), { target: { value: "Nowak" } });
  fireEvent.change(screen.getByLabelText(/Specjalizacja/), { target: { value: "Kardiologia" } });
  fireEvent.change(screen.getByLabelText(/Oddział/), { target: { value: "1" } });

  fireEvent.click(screen.getByText(/Dodaj lekarza/));

  expect(DoctorService.createDoctor).toHaveBeenCalledWith(
    expect.objectContaining({
      firstName: "Anna",
      lastName: "Nowak",
      specialization: "Kardiologia",
      departmentId: 1
    })
  );

  expect(await screen.findByText(/Lekarz został dodany/)).toBeInTheDocument();
});

test("obsługuje błąd przy dodawaniu lekarza", async () => {
  DoctorService.createDoctor.mockRejectedValue(new Error("fail"));
  render(<DoctorForm />);

  expect(await screen.findByText("Kardiologia")).toBeInTheDocument();

  fireEvent.change(screen.getByLabelText(/Imię/), { target: { value: "Anna" } });
  fireEvent.change(screen.getByLabelText(/Nazwisko/), { target: { value: "Nowak" } });
  fireEvent.change(screen.getByLabelText(/Specjalizacja/), { target: { value: "Kardiologia" } });
  fireEvent.change(screen.getByLabelText(/Oddział/), { target: { value: "1" } });

  fireEvent.click(screen.getByText(/Dodaj lekarza/));

  expect(await screen.findByText(/Nie udało się dodać lekarza/)).toBeInTheDocument();
});
