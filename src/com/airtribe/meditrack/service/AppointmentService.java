
package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DataStore;

import java.time.LocalDateTime;

import java.util.List;
import java.util.stream.Collectors;
import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.util.CSVUtil;

import java.io.IOException;
import java.util.ArrayList;


public class AppointmentService {

    private final DataStore<Appointment> appointmentStore =
            new DataStore<>();

    // Book a new appointment.
    public Appointment bookAppointment(
            Doctor doctor,
            Patient patient,
            LocalDateTime dateTime,
            String notes
    ) {
        if (doctor == null || patient == null || dateTime == null) {
            throw new InvalidDataException(
                    "Doctor, patient, and appointment date are required."
            );
        }

        if (dateTime.isBefore(LocalDateTime.now())) {
            throw new InvalidDataException(
                    "Appointment cannot be scheduled in the past."
            );
        }

        checkDoctorAvailability(doctor.getId(), dateTime, -1);

        Appointment appointment = new Appointment(
                doctor,
                patient,
                dateTime,
                notes
        );

        appointmentStore.add(appointment.getId(), appointment);

        System.out.println("Appointment booked successfully.");

        return appointment;
    }

    // Check whether the doctor already has a booked appointment
    // at the requested date and time.
    private void checkDoctorAvailability(
            int doctorId,
            LocalDateTime requestedDateTime,
            int excludedAppointmentId
    ) {
        boolean slotTaken = appointmentStore.findAll()
                .stream()
                .anyMatch(appointment ->
                        appointment.getDoctor().getId() == doctorId
                                && appointment.getId() != excludedAppointmentId
                                && appointment.getStatus() == AppointmentStatus.BOOKED
                                && appointment.getAppointmentDateTime()
                                .equals(requestedDateTime)
                );

        if (slotTaken) {
            throw new InvalidDataException(
                    "Doctor already has an appointment at this time."
            );
        }
    }

    // Find appointment by ID.
    public Appointment getAppointmentById(int id) {
        Appointment appointment = appointmentStore.findById(id);

        if (appointment == null) {
            throw new AppointmentNotFoundException(
                    "Appointment with ID " + id + " not found."
            );
        }

        return appointment;
    }

    // View all appointments.
    public List<Appointment> getAllAppointments() {
        return appointmentStore.findAll();
    }

    // View appointments for a particular doctor.
    public List<Appointment> getAppointmentsByDoctor(int doctorId) {
        return appointmentStore.findAll()
                .stream()
                .filter(appointment ->
                        appointment.getDoctor().getId() == doctorId)
                .collect(Collectors.toList());
    }

    // View appointments for a particular patient.
    public List<Appointment> getAppointmentsByPatient(int patientId) {
        return appointmentStore.findAll()
                .stream()
                .filter(appointment ->
                        appointment.getPatient().getId() == patientId)
                .collect(Collectors.toList());
    }

    // View only currently booked appointments.
    public List<Appointment> getBookedAppointments() {
        return appointmentStore.findAll()
                .stream()
                .filter(appointment ->
                        appointment.getStatus() == AppointmentStatus.BOOKED)
                .collect(Collectors.toList());
    }

    // Reschedule an existing appointment.
    public void rescheduleAppointment(
            int appointmentId,
            LocalDateTime newDateTime
    ) {
        Appointment appointment = getAppointmentById(appointmentId);

        if (newDateTime == null ||
                newDateTime.isBefore(LocalDateTime.now())) {
            throw new InvalidDataException(
                    "A valid future appointment date is required."
            );
        }

        if (appointment.getStatus() != AppointmentStatus.BOOKED) {
            throw new InvalidDataException(
                    "Only booked appointments can be rescheduled."
            );
        }

        checkDoctorAvailability(
                appointment.getDoctor().getId(),
                newDateTime,
                appointmentId
        );

        appointment.reschedule(newDateTime);
    }

    // Save appointments to CSV
    public void saveAppointmentsToCsv() throws IOException {

        List<String> lines = new ArrayList<>();

        lines.add(
                "id,doctorId,patientId,appointmentDateTime,status,notes,active"
        );

        for (Appointment appointment : getAllAppointments()) {

            String line = CSVUtil.toCsvRow(
                    String.valueOf(appointment.getId()),
                    String.valueOf(appointment.getDoctor().getId()),
                    String.valueOf(appointment.getPatient().getId()),
                    appointment.getAppointmentDateTime().toString(),
                    appointment.getStatus().name(),
                    appointment.getNotes(),
                    String.valueOf(appointment.isActive())
            );

            lines.add(line);
        }

        CSVUtil.writeLines(Constants.APPOINTMENT_FILE, lines);

        System.out.println("Appointment records saved successfully.");
    }
    // Load appointments and restore doctor/patient relationships
    public void loadAppointmentsFromCsv(
            DoctorService doctorService,
            PatientService patientService
    ) throws IOException {

        List<String> lines =
                CSVUtil.readLines(Constants.APPOINTMENT_FILE);

        if (lines.isEmpty()) {
            System.out.println("No appointment records found.");
            return;
        }

        int loadedCount = 0;

        // Skip CSV header
        for (int i = 1; i < lines.size(); i++) {

            String[] values = CSVUtil.parseCsvRow(lines.get(i));

            if (values.length != 7) {
                System.out.println(
                        "Skipping invalid appointment record: " + lines.get(i)
                );
                continue;
            }

            try {
                int id = Integer.parseInt(values[0]);
                int doctorId = Integer.parseInt(values[1]);
                int patientId = Integer.parseInt(values[2]);

                LocalDateTime dateTime =
                        LocalDateTime.parse(values[3]);

                AppointmentStatus status =
                        AppointmentStatus.valueOf(values[4]);

                String notes = values[5];

                if (!values[6].equalsIgnoreCase("true")
                        && !values[6].equalsIgnoreCase("false")) {
                    throw new IllegalArgumentException(
                            "Invalid active value."
                    );
                }

                boolean active = Boolean.parseBoolean(values[6]);

                // Avoid duplicate appointment IDs
                if (appointmentStore.exists(id)) {
                    continue;
                }

                // Retrieve existing doctor and patient
                Doctor doctor = doctorService.searchById(doctorId);
                Patient patient = patientService.searchById(patientId);

                if (doctor == null || patient == null) {
                    System.out.println(
                            "Skipping appointment " + id
                                    + ": doctor or patient not found."
                    );
                    continue;
                }

                /*
                 * Appointment constructor requires an available doctor.
                 * Temporarily enable the doctor while restoring the appointment.
                 */
                boolean originalAvailability = doctor.isAvailable();

                Appointment appointment;

                try {
                    doctor.setAvailable(true);

                    appointment = new Appointment(
                            id,
                            doctor,
                            patient,
                            dateTime,
                            notes
                    );

                } finally {
                    doctor.setAvailable(originalAvailability);
                }

                // Restore original appointment status
                if (status == AppointmentStatus.CANCELLED) {
                    appointment.cancel();
                } else if (status == AppointmentStatus.COMPLETED) {
                    appointment.complete();
                }

                // Restore original active state
                appointment.setActive(active);

                appointmentStore.add(id, appointment);
                loadedCount++;

            } catch (RuntimeException exception) {
                System.out.println(
                        "Skipping invalid appointment record: "
                                + exception.getMessage()
                );
            }
        }

        System.out.println(
                loadedCount + " appointment record(s) loaded successfully."
        );
    }

    // Cancel an appointment.
    public void cancelAppointment(int appointmentId) {
        Appointment appointment = getAppointmentById(appointmentId);
        appointment.cancel();
    }

    // Mark an appointment as completed.
    public void completeAppointment(int appointmentId) {
        Appointment appointment = getAppointmentById(appointmentId);
        appointment.complete();
    }

    public int getAppointmentCount() {
        return appointmentStore.size();
    }
}
