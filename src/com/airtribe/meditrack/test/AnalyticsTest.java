
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.AnalyticsService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class AnalyticsTest {

    public static void main(String[] args) {

        AnalyticsService analytics = new AnalyticsService();

        // Create sample doctors.
        Doctor doctor1 = new Doctor(
                "Dr. Amit Sharma",
                40,
                "amit@test.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800")
        );

        Doctor doctor2 = new Doctor(
                "Dr. Neha Verma",
                35,
                "neha@test.com",
                "9876543211",
                Specialization.DERMATOLOGY,
                new BigDecimal("1000")
        );

        List<Doctor> doctors = List.of(doctor1, doctor2);

        // Create sample patients.
        Patient patient1 = new Patient(
                "Rahul Patil",
                28,
                "rahul@test.com",
                "9876543212",
                "O+",
                "No known allergies"
        );

        Patient patient2 = new Patient(
                "Priya Patil",
                45,
                "priya@test.com",
                "9876543213",
                "A+",
                "Regular checkup"
        );

        Patient patient3 = new Patient(
                "Anita Sharma",
                32,
                "anita@test.com",
                "9876543214",
                "B+",
                "No known allergies"
        );

        List<Patient> patients =
                List.of(patient1, patient2, patient3);

        // Create sample appointments.
        Appointment appointment1 = new Appointment(
                doctor1,
                patient1,
                LocalDateTime.now().plusDays(1),
                "Regular checkup"
        );

        Appointment appointment2 = new Appointment(
                doctor2,
                patient2,
                LocalDateTime.now().plusDays(2),
                "Skin consultation"
        );

        appointment2.complete();

        List<Appointment> appointments =
                List.of(appointment1, appointment2);

        System.out.println("========== MEDITrack ANALYTICS ==========");

        // 1. Count patients above age 30.
        long olderPatients =
                analytics.countPatientsAboveAge(patients, 30);

        System.out.println(
                "\nPatients older than 30: " + olderPatients
        );

        // 2. Display patients sorted by name.
        System.out.println("\nPatients sorted by name:");

        List<Patient> sortedPatients =
                analytics.getPatientsSortedByName(patients);

        sortedPatients.forEach(patient ->
                System.out.println(patient.getName())
        );

        // 3. Appointment status statistics.
        System.out.println("\nAppointment status counts:");

        Map<AppointmentStatus, Long> statusCounts =
                analytics.countAppointmentsByStatus(appointments);

        statusCounts.forEach((status, count) ->
                System.out.println(status + ": " + count)
        );

        // 4. Average doctor consultation fee.
        BigDecimal averageFee =
                analytics.calculateAverageConsultationFee(doctors);

        System.out.println(
                "\nAverage consultation fee: Rs. " + averageFee
        );

        // 5. Search patients by name.
        System.out.println("\nSearch results for 'Priya':");

        List<Patient> searchResults =
                analytics.searchPatientsByName(patients, "Priya");

        searchResults.forEach(patient ->
                System.out.println(patient.getName())
        );

        System.out.println("\nAnalytics test completed.");
    }
}
