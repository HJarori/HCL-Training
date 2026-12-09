package hospital.service;

import hospital.model.Appointment;
import hospital.model.Booked;
import hospital.model.Cancelled;
import hospital.model.Doctor;
import hospital.model.Patient;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AppointmentService {
    private final DoctorPatientService doctorPatientService;
    private final List<Appointment> appointments = new ArrayList<>();
    private int nextAppointmentId = 5001;

    public AppointmentService(DoctorPatientService doctorPatientService) {
        this.doctorPatientService = doctorPatientService;
    }

    public Optional<Appointment> bookAppointment(
            int patientId, int doctorId, LocalDate date, LocalTime time) {
        Optional<Patient> patientOptional = doctorPatientService.findPatientById(patientId);
        Optional<Doctor> doctorOptional = doctorPatientService.findDoctorById(doctorId);

        if (patientOptional.isEmpty() || doctorOptional.isEmpty()) {
            return Optional.empty();
        }

        Patient patient = patientOptional.get();
        Doctor doctor = doctorOptional.get();

        boolean slotAlreadyBooked = appointments.stream()
                .filter(a -> a.doctor().id() == doctorId)
                .filter(a -> a.date().equals(date))
                .filter(a -> a.time().equals(time))
                .anyMatch(a -> a.status() instanceof Booked);

        if (slotAlreadyBooked) {
            throw new IllegalStateException(
                    "This doctor already has a booked appointment at that date and time.");
        }

        Appointment appointment = new Appointment(
                nextAppointmentId++, patient, doctor, date, time, doctor.fee(),
                new Booked());
        appointments.add(appointment);
        return Optional.of(appointment);
    }

    public Optional<Appointment> findById(int appointmentId) {
        return appointments.stream().filter(a -> a.id() == appointmentId).findFirst();
    }

    public List<Appointment> getAllAppointments() {
        return List.copyOf(appointments);
    }

    public boolean cancelAppointment(int appointmentId) {
        Optional<Appointment> found = findById(appointmentId);
        if (found.isEmpty() || found.get().status() instanceof Cancelled) {
            return false;
        }
        Appointment oldAppointment = found.get();
        appointments.set(appointments.indexOf(oldAppointment), oldAppointment.cancel());
        return true;
    }

    public List<Appointment> getTodaysAppointments() {
        LocalDate today = LocalDate.now();
        return appointments.stream().filter(a -> a.date().equals(today)).toList();
    }

    public void displayAppointments(List<Appointment> list) {
        if (list.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        list.forEach(this::printAppointment);
    }

    public void printAppointment(Appointment a) {
        var dateFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        var timeFormat = DateTimeFormatter.ofPattern("hh:mm a");
        System.out.printf("""
                ---------------------------------------------
                Appointment ID : %d
                Patient         : %s (ID: %d)
                Doctor          : %s (ID: %d)
                Date            : %s
                Time            : %s
                Consultation Fee: Rs.%.2f
                Status          : %s
                ---------------------------------------------
                """,
                a.id(), a.patient().name(), a.patient().id(),
                a.doctor().name(), a.doctor().id(),
                a.date().format(dateFormat), a.time().format(timeFormat),
                a.fee(), a.statusText());
    }
}
