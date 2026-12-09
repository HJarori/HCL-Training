package hospital.app;

import hospital.model.Appointment;
import hospital.service.AnalyticsService;
import hospital.service.AppointmentService;
import hospital.service.DoctorPatientService;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        var doctorPatientService = new DoctorPatientService();
        var appointmentService = new AppointmentService(doctorPatientService);
        var analyticsService = new AnalyticsService(appointmentService);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> doctorPatientService.displayAllDoctors();
                case 2 -> searchDoctor(doctorPatientService);
                case 3 -> searchPatient(doctorPatientService);
                case 4 -> bookAppointment(appointmentService);
                case 5 -> appointmentService.displayAppointments(appointmentService.getAllAppointments());
                case 6 -> searchAppointment(appointmentService);
                case 7 -> cancelAppointment(appointmentService);
                case 8 -> appointmentService.displayAppointments(appointmentService.getTodaysAppointments());
                case 9 -> analyticsService.printHospitalReport();
                case 10 -> analyticsService.generateAsyncReport();
                case 11 -> {
                    running = false;
                    System.out.println("Thank you for using the Hospital Appointment System.");
                }
                default -> System.out.println("Invalid choice. Please select 1 to 11.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("""
                ==========================================
                   HOSPITAL APPOINTMENT MANAGEMENT
                ==========================================
                1. Display All Doctors
                2. Search Doctor By Specialization
                3. Search Patient By ID
                4. Book Appointment
                5. Display All Appointments
                6. Search Appointment By ID
                7. Cancel Appointment
                8. Display Today's Appointments
                9. Generate Hospital Report
                10. Generate Async Report
                11. Exit
                ==========================================
                """);
    }

    private static void searchDoctor(DoctorPatientService service) {
        String specialization = readText("Enter specialization: ");
        var results = service.searchBySpecialization(specialization);
        if (results.isEmpty()) System.out.println("No doctor found for this specialization.");
        else results.forEach(System.out::println);
    }

    private static void searchPatient(DoctorPatientService service) {
        int id = readInt("Enter Patient ID: ");
        service.findPatientById(id).ifPresentOrElse(
                System.out::println, () -> System.out.println("Patient not found."));
    }

    private static void bookAppointment(AppointmentService service) {
        System.out.println("\n========== BOOK APPOINTMENT ==========");
        int patientId = readInt("Enter Patient ID: ");
        int doctorId = readInt("Enter Doctor ID: ");
        try {
            LocalDate date = LocalDate.parse(readText("Enter Date (yyyy-MM-dd): "));
            LocalTime time = LocalTime.parse(readText("Enter Time (HH:mm): "));
            Optional<Appointment> result = service.bookAppointment(patientId, doctorId, date, time);
            if (result.isPresent()) {
                System.out.println("\nAppointment booked successfully!");
                service.printAppointment(result.get());
            } else {
                System.out.println("Invalid Patient ID or Doctor ID. Booking not completed.");
            }
        } catch (DateTimeParseException exception) {
            System.out.println("Invalid date/time. Use yyyy-MM-dd and HH:mm.");
        } catch (IllegalStateException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static void searchAppointment(AppointmentService service) {
        int id = readInt("Enter Appointment ID: ");
        service.findById(id).ifPresentOrElse(
                service::printAppointment, () -> System.out.println("Appointment not found."));
    }

    private static void cancelAppointment(AppointmentService service) {
        int id = readInt("Enter Appointment ID to cancel: ");
        if (service.cancelAppointment(id)) System.out.println("Appointment cancelled successfully.");
        else System.out.println("Appointment not found or already cancelled.");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().strip();
            if (value.isBlank()) {
                System.out.println("Input cannot be blank.");
                continue;
            }
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().strip();
            if (!value.isBlank()) return value;
            System.out.println("Input cannot be blank.");
        }
    }
}
