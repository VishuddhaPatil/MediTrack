
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.factory.PersonFactory;

import java.math.BigDecimal;

public class FactoryTest {

    public static void main(String[] args) {

        System.out.println("========== FACTORY PATTERN TEST ==========");

        // Create a doctor through the factory.
        Doctor doctor = PersonFactory.createDoctor(
                "Dr. Amit Sharma",
                40,
                "amit@test.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800.00")
        );

        // Create a patient through the factory.
        Patient patient = PersonFactory.createPatient(
                "Priya Patil",
                28,
                "priya@test.com",
                "9876543211",
                "O+",
                "Regular checkup"
        );

        System.out.println("\n========== CREATED DOCTOR ==========");
        doctor.displayDetails();

        System.out.println("\n========== CREATED PATIENT ==========");
        patient.displayDetails();

        if (doctor != null && patient != null) {
            System.out.println("\nFactory test PASSED!");
        } else {
            System.out.println("\nFactory test FAILED!");
        }
    }
}
