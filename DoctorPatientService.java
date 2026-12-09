package hospital.service;

import hospital.data.HospitalData;
import hospital.model.Doctor;
import hospital.model.Patient;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class DoctorPatientService {
    private final List<Doctor> doctors = HospitalData.DOCTORS;
    private final Map<Integer, Patient> patients = HospitalData.PATIENTS;

    public void displayAllDoctors() {
        System.out.println("\n========== DOCTOR LIST ==========");
        Consumer<Doctor> printer = System.out::println;
        doctors.forEach(printer);
    }

    public List<Doctor> searchBySpecialization(String specialization) {
        Predicate<Doctor> matches = doctor ->
                doctor.specialization().equalsIgnoreCase(specialization.strip());
        return doctors.stream().filter(matches).toList();
    }

    public Optional<Patient> findPatientById(int patientId) {
        return Optional.ofNullable(patients.get(patientId));
    }

    public Optional<Doctor> findDoctorById(int doctorId) {
        return doctors.stream().filter(doctor -> doctor.id() == doctorId).findFirst();
    }

    public List<Doctor> doctorsWithFeeAbove600() {
        Predicate<Doctor> feeAbove600 = doctor -> doctor.fee() > 600;
        return doctors.stream().filter(feeAbove600).toList();
    }

    public List<Doctor> sortDoctorsByFee() {
        return doctors.stream().sorted(Comparator.comparingDouble(Doctor::fee)).toList();
    }

    public void displayDoctorsWithFeeAbove600() {
        doctorsWithFeeAbove600().forEach(System.out::println);
    }

    public void displayDoctorsSortedByFee() {
        sortDoctorsByFee().forEach(System.out::println);
    }

    public Supplier<List<Doctor>> doctorSupplier() {
        return () -> doctors;
    }

    public Function<Doctor, String> doctorSummary() {
        return doctor -> doctor.name() + " - " + doctor.specialization()
                + " - Rs." + doctor.fee();
    }
}
