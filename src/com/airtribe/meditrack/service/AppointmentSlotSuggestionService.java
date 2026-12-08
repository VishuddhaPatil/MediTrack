
package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Doctor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class AppointmentSlotSuggestionService {

    public List<LocalDateTime> suggestAvailableSlots(
            Doctor doctor,
            List<Appointment> appointments,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            int durationMinutes) {

        if (doctor == null || appointments == null || date == null
                || startTime == null || endTime == null) {
            throw new IllegalArgumentException(
                    "Doctor, appointments, date and times are required."
            );
        }

        if (!doctor.isAvailable()) {
            return List.of();
        }

        if (durationMinutes <= 0 || !startTime.isBefore(endTime)) {
            throw new IllegalArgumentException(
                    "Invalid appointment duration or working hours."
            );
        }

        List<LocalDateTime> suggestions = new ArrayList<>();

        LocalTime currentTime = startTime;

        while (!currentTime.plusMinutes(durationMinutes).isAfter(endTime)) {

            LocalDateTime proposedStart = LocalDateTime.of(date, currentTime);
            LocalDateTime proposedEnd =
                    proposedStart.plusMinutes(durationMinutes);

            boolean slotAvailable = true;

            for (Appointment existing : appointments) {

                if (existing == null) {
                    continue;
                }

                // Ignore appointments belonging to other doctors.
                if (existing.getDoctor().getId() != doctor.getId()) {
                    continue;
                }

                // Only booked appointments block a time slot.
                if (existing.getStatus() != AppointmentStatus.BOOKED) {
                    continue;
                }

                LocalDateTime existingStart =
                        existing.getAppointmentDateTime();

                LocalDateTime existingEnd =
                        existingStart.plusMinutes(durationMinutes);

                // Check whether the proposed slot overlaps an existing one.
                boolean overlaps =
                        proposedStart.isBefore(existingEnd)
                                && proposedEnd.isAfter(existingStart);

                if (overlaps) {
                    slotAvailable = false;
                    break;
                }
            }

            if (slotAvailable) {
                suggestions.add(proposedStart);
            }

            currentTime = currentTime.plusMinutes(durationMinutes);
        }

        return suggestions;
    }
}
