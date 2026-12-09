# Smart Hospital Appointment Management System

Console-based hospital appointment management application using **Core Java 21**.

## Modules

| Module | Class | Features |
|---|---|---|
| 1. Doctor & Patient Management | `DoctorPatientService` | Display/search doctors, search patients, filter and sort doctors |
| 2. Appointment Booking & Management | `AppointmentService` | Book, search, display, cancel, today's appointments, duplicate-slot validation |
| 3. Hospital Analytics & Async Report | `AnalyticsService` | Counts, revenue, doctor-wise grouping, busiest doctor, asynchronous report |
| Application | `Main` | Console menu and integration |

## Requirements
- JDK 21 or later
- No external libraries or frameworks

Java 21 is recommended because this project uses sealed types and pattern matching for switch.

## Project structure

```text
SmartHospitalAppointmentManagement/
├── README.md
└── src/hospital/
    ├── app/Main.java
    ├── data/HospitalData.java
    ├── model/
    │   ├── Appointment.java
    │   ├── AppointmentStatus.java
    │   ├── Doctor.java
    │   └── Patient.java
    └── service/
        ├── AnalyticsService.java
        ├── AppointmentService.java
        └── DoctorPatientService.java
```

## Run

Open a terminal in the project root.

```bash
mkdir out
javac -d out src/hospital/model/*.java src/hospital/data/*.java src/hospital/service/*.java src/hospital/app/*.java
java -cp out hospital.app.Main
```

## Predefined data

### Doctors

| ID | Name | Specialization | Fee |
|---:|---|---|---:|
| 101 | Dr. Amit | Cardiologist | ₹800 |
| 102 | Dr. Priya | Dermatologist | ₹600 |
| 103 | Dr. Rahul | Neurologist | ₹1000 |
| 104 | Dr. Neha | Dentist | ₹500 |
| 105 | Dr. Karan | Orthopedic | ₹700 |

The assessment does not provide patient records, although it requires patient search and appointment booking by Patient ID. This implementation therefore supplies editable sample patients in `HospitalData.java`: 201 Rahul, 202 Sneha, 203 Arjun, 204 Priya, 205 Aditi.

## Menu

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

## Business rules and assumptions

- Appointment IDs start at `5001` and increment automatically.
- Consultation fee is taken from the selected doctor's record.
- A doctor cannot have two **BOOKED** appointments at the same date and time. A cancelled slot may be booked again.
- Invalid patient and doctor IDs are handled using `Optional`.
- Date input: `yyyy-MM-dd` (e.g. `2026-12-10`); time input: `HH:mm` (e.g. `10:30`).
- Revenue includes only BOOKED appointments.
- Analytics use appointments created during the current run. Data is in memory and resets when the program exits.

## Java concepts demonstrated

| Concept | Implementation |
|---|---|
| Records | Doctor, Patient, Appointment and status records |
| `List.of()` / `Map.of()` | Predefined data |
| Lambda expressions | Filtering and sorting |
| Predicate, Function, Consumer, Supplier | DoctorPatientService |
| Method references | Stream operations and printing |
| Stream API / Collectors | Searching, filtering, grouping and counting |
| Optional | Patient and doctor lookup |
| LocalDate / LocalTime | Appointment date and time |
| Switch expressions | Console menu |
| Sealed interface / pattern matching | Appointment status |
| `strip()` / `isBlank()` | Input validation |
| Callable / Future / ExecutorService | Two asynchronous analytics tasks |
| CompletableFuture | Async report pipeline |
| `thenApply()` / `thenAccept()` | Formatting and printing async result |
| Text blocks / `var` | Report and local variable inference |

## GitHub submission

Create a GitHub repository, extract this folder, then run:

```bash
git init
git add .
git commit -m "Add Smart Hospital Appointment Management System"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/smart-hospital-appointment-management.git
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.
