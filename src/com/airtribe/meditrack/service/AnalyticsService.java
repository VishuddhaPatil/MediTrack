
package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AnalyticsService {

    // Count patients older than a specified age.
    public long countPatientsAboveAge(
            List<Patient> patients, int age) {

        return patients.stream()
                .filter(patient -> patient.getAge() > age)
                .count();
    }

    // Return patients sorted alphabetically by name.
    public List<Patient> getPatientsSortedByName(
            List<Patient> patients) {

        return patients.stream()
                .sorted(Comparator.comparing(Patient::getName))
                .collect(Collectors.toList());
    }

    // Count appointments by their current status.
    public Map<AppointmentStatus, Long> countAppointmentsByStatus(
            List<Appointment> appointments) {

        return appointments.stream()
                .collect(Collectors.groupingBy(
                        Appointment::getStatus,
                        Collectors.counting()
                ));
    }

    // Calculate average doctor consultation fee.
    public BigDecimal calculateAverageConsultationFee(
            List<Doctor> doctors) {

        if (doctors == null || doctors.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal total = doctors.stream()
                .map(Doctor::getConsultationFee)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return total.divide(
                BigDecimal.valueOf(doctors.size()),
                2,
                java.math.RoundingMode.HALF_UP
        );
    }

    // Find patients matching a name.
    public List<Patient> searchPatientsByName(
            List<Patient> patients, String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }

        return patients.stream()
                .filter(patient ->
                        patient.getName().toLowerCase()
                                .contains(keyword.toLowerCase().trim()))
                .collect(Collectors.toList());
    }
}
