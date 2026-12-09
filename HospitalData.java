package hospital.data;

import hospital.model.Doctor;
import hospital.model.Patient;
import java.util.List;
import java.util.Map;

public final class HospitalData {
    private HospitalData() {}

    public static final List<Doctor> DOCTORS = List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    // Patient records were not supplied in the assessment; these are editable samples.
    public static final Map<Integer, Patient> PATIENTS = Map.of(
            201, new Patient(201, "Rahul"),
            202, new Patient(202, "Sneha"),
            203, new Patient(203, "Arjun"),
            204, new Patient(204, "Priya"),
            205, new Patient(205, "Aditi")
    );
}
