
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Person;
import com.airtribe.meditrack.entity.Specialization;

import java.math.BigDecimal;

public class DoctorPatientTest {

    public static void main(String[] args) {

        System.out.println("===== MEDITrack ENTITY TEST =====");

        Doctor doctor = new Doctor(
                "Dr. Sharma",
                42,
                "sharma@meditrack.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800.00")
        );

        Patient patient = new Patient(
                "Rahul Patil",
                28,
                "rahul@gmail.com",
                "9876543211",
                "O+",
                "Diabetes"
        );

        // Display doctor details.
        doctor.displayDetails();

        System.out.println();

        // Display patient details.
        patient.displayDetails();

        System.out.println();

        // Runtime polymorphism.
        System.out.println("===== POLYMORPHISM TEST =====");

        Person person1 = doctor;
        Person person2 = patient;

        person1.displayDetails();
        System.out.println();

        person2.displayDetails();

        System.out.println();

        // Doctor availability.
        doctor.setAvailable(false);
        doctor.displayDoctorSchedule();

        // Patient history update.
        patient.updateMedicalHistory("Diabetes and high blood pressure");

        System.out.println();

        System.out.println(
                "Total Persons Created: " + Person.getTotalPersons()
        );

        System.out.println("===== TEST COMPLETED =====");
    }
}
