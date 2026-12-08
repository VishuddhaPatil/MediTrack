
package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.exception.InvalidDataException;

import java.math.BigDecimal;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.IdGenerator;
public class Doctor extends Person {

    private final Specialization specialization;
    private BigDecimal consultationFee;
    private boolean available;


    // Copy constructor.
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

    // Constructor chaining: this() calls the main constructor.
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

    // Main constructor.
    public Doctor(int id, String name, int age, String email, String phone,
                  Specialization specialization, BigDecimal consultationFee) {

        super(id, name, age, email, phone);

        if (specialization == null) {
            throw new InvalidDataException("Doctor specialization is required.");
        }

        this.specialization = specialization;
        setConsultationFee(consultationFee);
        this.available = true;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public BigDecimal getConsultationFee() {
        return consultationFee;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setConsultationFee(BigDecimal consultationFee) {
        if (consultationFee == null ||
                consultationFee.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidDataException(
                    "Consultation fee must be greater than zero."
            );
        }

        this.consultationFee = consultationFee;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Method overriding.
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

    public void displayDoctorSchedule() {
        System.out.println(
                "Doctor " + getName() +
                        " is currently " +
                        (available ? "available." : "unavailable.")
        );
    }
}
