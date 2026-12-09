package hospital.service;

import hospital.model.Appointment;
import hospital.model.Booked;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

public class AnalyticsService {
    private final AppointmentService appointmentService;

    public AnalyticsService(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    private java.util.List<Appointment> appointments() {
        return appointmentService.getAllAppointments();
    }

    public long totalAppointments() {
        return appointments().size();
    }

    public long bookedAppointments() {
        return appointments().stream().filter(a -> a.status() instanceof Booked).count();
    }

    public long cancelledAppointments() {
        return totalAppointments() - bookedAppointments();
    }

    public double totalRevenue() {
        return appointments().stream()
                .filter(a -> a.status() instanceof Booked)
                .mapToDouble(Appointment::fee).sum();
    }

    public Map<String, Long> appointmentsByDoctor() {
        return appointments().stream().collect(Collectors.groupingBy(
                a -> a.doctor().name(), Collectors.counting()));
    }

    public String doctorWithHighestAppointments() {
        return appointmentsByDoctor().entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + e.getValue() + " appointments)")
                .orElse("No appointments available");
    }

    public void printHospitalReport() {
        var grouped = appointmentsByDoctor();
        StringBuilder doctorLines = new StringBuilder();
        grouped.forEach((doctor, count) ->
                doctorLines.append(String.format("%-20s : %d%n", doctor, count)));
        if (grouped.isEmpty()) doctorLines.append("No appointments available.\n");

        String report = """
                ========== HOSPITAL REPORT ==========
                Total Appointments     : %d
                Booked Appointments   : %d
                Cancelled Appointments: %d
                Total Revenue         : Rs.%.2f

                Doctor Wise Appointments:
                %s
                Doctor with Most Appointments: %s
                =====================================
                """.formatted(totalAppointments(), bookedAppointments(),
                cancelledAppointments(), totalRevenue(), doctorLines,
                doctorWithHighestAppointments());
        System.out.println(report);
    }

    // Two separate tasks calculate appointment statistics and revenue.
    public void generateAsyncReport() {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            Callable<String> statisticsTask = () -> "Total: " + totalAppointments()
                    + ", Booked: " + bookedAppointments()
                    + ", Cancelled: " + cancelledAppointments()
                    + ", Busiest doctor: " + doctorWithHighestAppointments();

            Callable<Double> revenueTask = this::totalRevenue;

            Future<String> statisticsFuture = executor.submit(statisticsTask);
            Future<Double> revenueFuture = executor.submit(revenueTask);

            System.out.println("\n========== ASYNC HOSPITAL REPORT ==========");
            System.out.println("Appointment statistics: " + statisticsFuture.get());
            System.out.printf("Total revenue: Rs.%.2f%n", revenueFuture.get());
            System.out.println("Async report generated successfully.");
        } catch (Exception exception) {
            System.out.println("Unable to generate async report: " + exception.getMessage());
        } finally {
            executor.shutdown();
        }

        CompletableFuture.supplyAsync(this::totalRevenue)
                .thenApply(revenue -> "Revenue calculated asynchronously: Rs."
                        + String.format("%.2f", revenue))
                .thenAccept(System.out::println)
                .join();
    }
}
