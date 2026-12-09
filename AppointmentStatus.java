package hospital.model;

public sealed interface AppointmentStatus permits Booked, Cancelled {
}
