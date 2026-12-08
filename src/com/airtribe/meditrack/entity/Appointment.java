package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.IdGenerator;
import java.time.LocalDateTime;

public class Appointment extends MedicalEntity implements Cloneable {


        private final Doctor doctor;
        private final Patient patient;
        private LocalDateTime appointmentDateTime;
        private AppointmentStatus status;
        private String notes;


    // Copy constructor.
    private Appointment(Appointment original, boolean deepCopy) {

        super(IdGenerator.generateId());

        if (deepCopy) {
            this.doctor = new Doctor(original.doctor);
            this.patient = original.patient.deepCopy();
        } else {
            this.doctor = original.doctor;
            this.patient = original.patient;
        }

        this.appointmentDateTime = original.appointmentDateTime;
        this.status = original.status;
        this.notes = original.notes;

        setActive(original.isActive());
    }

    // Shallow copy: shares Doctor and Patient objects.
    public Appointment shallowCopy() {
        return new Appointment(this, false);
    }

    // Deep copy: creates independent Doctor and Patient objects.
    public Appointment deepCopy() {
        return new Appointment(this, true);
    }

    @Override
    public Appointment clone() {
        return deepCopy();
    }

    // Constructor that automatically generates an ID.
        public Appointment(
                Doctor doctor,
                Patient patient,
                LocalDateTime appointmentDateTime,
                String notes
        ) {
            this(
                    IdGenerator.generateId(),
                    doctor,
                    patient,
                    appointmentDateTime,
                    notes
            );
        }

        // Main constructor.
        public Appointment(
                int id,
                Doctor doctor,
                Patient patient,
                LocalDateTime appointmentDateTime,
                String notes
        ) {
            super(id);

            if (doctor == null) {
                throw new InvalidDataException("Doctor is required.");
            }

            if (patient == null) {
                throw new InvalidDataException("Patient is required.");
            }

            if (!doctor.isAvailable()) {
                throw new InvalidDataException(
                        "Doctor is currently unavailable."
                );
            }

            this.doctor = doctor;
            this.patient = patient;
            setAppointmentDateTime(appointmentDateTime);
            this.status = AppointmentStatus.BOOKED;
            this.notes = (notes == null || notes.trim().isEmpty())
                    ? "No additional notes"
                    : notes.trim();
        }

        public Doctor getDoctor() {
            return doctor;
        }

        public Patient getPatient() {
            return patient;
        }

        public LocalDateTime getAppointmentDateTime() {
            return appointmentDateTime;
        }

        public AppointmentStatus getStatus() {
            return status;
        }

        public String getNotes() {
            return notes;
        }

        public void setAppointmentDateTime(
                LocalDateTime appointmentDateTime
        ) {
            if (appointmentDateTime == null) {
                throw new InvalidDataException(
                        "Appointment date and time are required."
                );
            }

            this.appointmentDateTime = appointmentDateTime;
        }

        public void setNotes(String notes) {
            this.notes = (notes == null || notes.trim().isEmpty())
                    ? "No additional notes"
                    : notes.trim();
        }

        // Reschedule an appointment.
        public void reschedule(LocalDateTime newDateTime) {
            if (status != AppointmentStatus.BOOKED) {
                throw new InvalidDataException(
                        "Only booked appointments can be rescheduled."
                );
            }

            setAppointmentDateTime(newDateTime);

            System.out.println("Appointment rescheduled successfully.");
        }

        // Cancel an appointment.
        public void cancel() {
            if (status != AppointmentStatus.BOOKED) {
                throw new InvalidDataException(
                        "Only booked appointments can be cancelled."
                );
            }

            status = AppointmentStatus.CANCELLED;
            setActive(false);

            System.out.println("Appointment cancelled successfully.");
        }

        // Mark an appointment as completed.
        public void complete() {
            if (status != AppointmentStatus.BOOKED) {
                throw new InvalidDataException(
                        "Only booked appointments can be completed."
                );
            }

            status = AppointmentStatus.COMPLETED;
            setActive(false);

            System.out.println("Appointment marked as completed.");
        }

        @Override
        public String getEntityType() {
            return "APPOINTMENT";
        }

        public void displayAppointmentDetails() {
            System.out.println("===== APPOINTMENT DETAILS =====");
            System.out.println("Appointment ID: " + getId());
            System.out.println("Doctor: " + doctor.getName());
            System.out.println("Patient: " + patient.getName());
            System.out.println("Date and Time: " + appointmentDateTime);
            System.out.println("Status: " + status);
            System.out.println("Notes: " + notes);
            System.out.println("Active: " + isActive());
        }
    }

