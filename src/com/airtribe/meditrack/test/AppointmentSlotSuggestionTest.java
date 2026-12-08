
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.AppointmentSlotSuggestionService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class AppointmentSlotSuggestionTest {

    public static void main(String[] args) {

        System.out.println("========== APPOINTMENT SLOT SUGGESTION TEST ==========");

        Doctor doctor = new Doctor(
                "Amit Sharma",
                40,
                "amit@example.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800")
        );

        LocalDate appointmentDate = LocalDate.now().plusDays(1);

        // Existing appointment occupies the 10 AM slot.
        Appointment existingAppointment = new Appointment(
                doctor,
                new Patient(
                        "Priya Patil",
                        28,
                        "priya@example.com",
                        "9876543211",
                        "O+",
                        "Regular checkup"
                ),
                LocalDateTime.of(appointmentDate, LocalTime.of(10, 0)),
                "Existing appointment"
        );

        List<Appointment> appointments = new ArrayList<>();
        appointments.add(existingAppointment);

        AppointmentSlotSuggestionService suggestionService =
                new AppointmentSlotSuggestionService();

        List<LocalDateTime> suggestions =
                suggestionService.suggestAvailableSlots(
                        doctor,
                        appointments,
                        appointmentDate,
                        LocalTime.of(9, 0),
                        LocalTime.of(12, 0),
                        60
                );

        System.out.println("\nExisting appointment:");
        System.out.println(existingAppointment.getAppointmentDateTime());

        System.out.println("\nSuggested available slots:");

        for (LocalDateTime slot : suggestions) {
            System.out.println(slot);
        }

        System.out.println("\n--- VERIFICATION ---");

        if (suggestions.size() == 2
                && suggestions.get(0).getHour() == 9
                && suggestions.get(1).getHour() == 11) {

            System.out.println("Existing appointment conflict: PASSED");
            System.out.println("Available slot suggestions: PASSED");
            System.out.println("\nAppointment slot suggestion test PASSED!");

        } else {
            System.out.println("Appointment slot suggestion test FAILED!");
        }
    }
}
