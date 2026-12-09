package hospital.model;

import java.time.LocalDate;
import java.time.LocalTime;

public record Appointment(
        int id,
        Patient patient,
        Doctor doctor,
        LocalDate date,
        LocalTime time,
        double fee,
        AppointmentStatus status
) {
    public String statusText() {
        return switch (status) {
            case Booked ignored -> "BOOKED";
            case Cancelled ignored -> "CANCELLED";
        };
    }

    public Appointment cancel() {
        return new Appointment(id, patient, doctor, date, time, fee, new Cancelled());
    }
}
