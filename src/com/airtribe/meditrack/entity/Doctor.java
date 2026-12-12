
package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.IdGenerator;

import java.math.BigDecimal;

/**
 * Represents a doctor working at the hospital.
 *
 * <p>A Doctor inherits personal information from Person and maintains
 * specialization, consultation fee, and availability details.</p>
 *
 * @author MediTrack
 * @version 1.0
 */
public class Doctor extends Person {

    /** Medical specialization of the doctor. */
    private final Specialization specialization;

    /** Consultation fee charged by the doctor. */
    private BigDecimal consultationFee;

    /** Indicates whether the doctor is currently available. */
    private boolean available;

    /**
     * Creates a doctor by copying the details of another doctor.
     *
     * @param original doctor whose details will be copied
     */
    public Doctor(Doctor original) {
        super(
                original.getId(),
                original.getName(),
                original.getAge(),
                original.getEmail(),
                original.getPhone()
        );

        this.specialization = original.specialization;
        this.consultationFee = original.consultationFee;
        this.available = original.available;
    }

    /**
     * Creates a doctor with an automatically generated ID.
     *
     * @param name doctor's name
     * @param age doctor's age
     * @param email doctor's email address
     * @param phone doctor's phone number
     * @param specialization doctor's medical specialization
     * @param consultationFee doctor's consultation fee
     */
    public Doctor(String name, int age, String email, String phone,
                  Specialization specialization, BigDecimal consultationFee) {
        this(
                IdGenerator.generateId(),
                name,
                age,
                email,
                phone,
                specialization,
                consultationFee
        );
    }

    /**
     * Creates a doctor using the supplied ID and personal details.
     *
     * @param id doctor's unique ID
     * @param name doctor's name
     * @param age doctor's age
     * @param email doctor's email address
     * @param phone doctor's phone number
     * @param specialization doctor's medical specialization
     * @param consultationFee doctor's consultation fee
     * @throws InvalidDataException if specialization or consultation fee is invalid
     */
    public Doctor(int id, String name, int age, String email, String phone,
                  Specialization specialization, BigDecimal consultationFee) {

        super(id, name, age, email, phone);
        IdGenerator.ensureAtLeast(id);

        if (specialization == null) {
            throw new InvalidDataException("Doctor specialization is required.");
        }

        this.specialization = specialization;
        setConsultationFee(consultationFee);
        this.available = true;
    }

    /**
     * Returns the doctor's specialization.
     *
     * @return doctor's specialization
     */
    public Specialization getSpecialization() {
        return specialization;
    }

    /**
     * Returns the doctor's consultation fee.
     *
     * @return consultation fee
     */
    public BigDecimal getConsultationFee() {
        return consultationFee;
    }

    /**
     * Checks whether the doctor is available.
     *
     * @return true if available; otherwise false
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Updates the doctor's consultation fee.
     *
     * @param consultationFee new consultation fee
     * @throws InvalidDataException if the fee is null or not greater than zero
     */
    public void setConsultationFee(BigDecimal consultationFee) {
        if (consultationFee == null ||
                consultationFee.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidDataException(
                    "Consultation fee must be greater than zero."
            );
        }

        this.consultationFee = consultationFee;
    }

    /**
     * Updates the doctor's availability status.
     *
     * @param available true if the doctor is available; otherwise false
     */
    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Displays the doctor's complete details.
     * Overrides the displayDetails() method from Person.
     */
    @Override
    public void displayDetails() {
        System.out.println("===== DOCTOR DETAILS =====");
        System.out.println("Doctor ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + getPhone());
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: Rs. " + consultationFee);
        System.out.println("Available: " + available);
    }

    /**
     * Displays the doctor's current availability schedule.
     */
    public void displayDoctorSchedule() {
        System.out.println(
                "Doctor " + getName() +
                        " is currently " +
                        (available ? "available." : "unavailable.")
        );
    }
}
