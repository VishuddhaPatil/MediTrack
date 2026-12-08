
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.AppointmentService;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AppointmentServiceTest {

    public static void main(String[] args) {

        System.out.println("===== APPOINTMENT SERVICE TEST =====");

        AppointmentService service = new AppointmentService();

        Doctor doctor = new Doctor(
                "Dr. Sharma",
                42,
                "sharma@meditrack.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800.00")
        );

        Patient patient1 = new Patient(
                "Rahul Patil", 28,
                "rahul@gmail.com", "9876543211",
                "O+", "Diabetes"
        );

        Patient patient2 = new Patient(
                "Priya Sharma", 30,
                "priya@gmail.com", "9876543212",
                "A+", "Asthma"
        );

        LocalDateTime slot = LocalDateTime.now()
                .plusDays(2)
                .withSecond(0)
                .withNano(0);

        // 1. Book appointment.
        Appointment appointment1 = service.bookAppointment(
                doctor,
                patient1,
                slot,
                "Regular checkup"
        );

        System.out.println(
                "Booked appointment ID: " + appointment1.getId()
        );

        // 2. Test double booking.
        System.out.println("\n===== CONFLICT TEST =====");

        try {
            service.bookAppointment(
                    doctor,
                    patient2,
                    slot,
                    "Second appointment"
            );

            System.out.println("ERROR: Double booking was allowed.");

        } catch (InvalidDataException exception) {
            System.out.println(
                    "Conflict detected: " + exception.getMessage()
            );
        }

        // 3. Reschedule the first appointment.
        System.out.println("\n===== RESCHEDULE TEST =====");

        LocalDateTime newSlot = slot.plusHours(1);

        service.rescheduleAppointment(
                appointment1.getId(),
                newSlot
        );

        System.out.println(
                "Updated date: " +
                        service.getAppointmentById(
                                appointment1.getId()
                        ).getAppointmentDateTime()
        );

        // 4. Book the original slot for another patient.
        System.out.println("\n===== SLOT RELEASE TEST =====");

        Appointment appointment2 = service.bookAppointment(
                doctor,
                patient2,
                slot,
                "Follow-up checkup"
        );

        System.out.println(
                "Second patient booked successfully. ID: " +
                        appointment2.getId()
        );

        // 5. View patient appointments.
        System.out.println("\n===== PATIENT SEARCH TEST =====");

        System.out.println(
                "Rahul's appointments: " +
                        service.getAppointmentsByPatient(
                                patient1.getId()
                        ).size()
        );

        // 6. Cancel the first appointment.
        System.out.println("\n===== CANCELLATION TEST =====");

        service.cancelAppointment(appointment1.getId());

        System.out.println(
                "Final status: " + appointment1.getStatus()
        );

        // 7. Complete the second appointment.
        System.out.println("\n===== COMPLETION TEST =====");

        service.completeAppointment(appointment2.getId());

        System.out.println(
                "Final status: " + appointment2.getStatus()
        );

        // 8. Final counts.
        System.out.println("\n===== FINAL COUNTS =====");

        System.out.println(
                "All appointments: " + service.getAppointmentCount()
        );

        System.out.println(
                "Booked appointments: " +
                        service.getBookedAppointments().size()
        );

        System.out.println("===== TEST COMPLETED =====");
    }
}
