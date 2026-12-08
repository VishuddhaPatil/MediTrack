
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CloningTest {

    public static void main(String[] args) {

        System.out.println("===== PATIENT CLONING TEST =====");

        Patient originalPatient = new Patient(
                "Rahul Patil",
                28,
                "rahul@gmail.com",
                "9876543211",
                "O+",
                "Diabetes"
        );

        // Create shallow and deep copies.
        Patient shallowPatient = originalPatient.shallowCopy();
        Patient deepPatient = originalPatient.deepCopy();

        originalPatient.getMedicalRecord()
                .addCondition("High blood pressure");

        System.out.println(
                "Original: " + originalPatient.getMedicalHistory()
        );

        System.out.println(
                "Shallow: " + shallowPatient.getMedicalHistory()
        );

        System.out.println(
                "Deep: " + deepPatient.getMedicalHistory()
        );

        // Shallow shares the record; deep does not.
        System.out.println(
                "Shallow shares record: " +
                        (originalPatient.getMedicalRecord()
                                == shallowPatient.getMedicalRecord())
        );

        System.out.println(
                "Deep shares record: " +
                        (originalPatient.getMedicalRecord()
                                == deepPatient.getMedicalRecord())
        );

        System.out.println("\n===== APPOINTMENT CLONING TEST =====");

        Doctor doctor = new Doctor(
                "Dr. Sharma",
                42,
                "sharma@meditrack.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800.00")
        );

        Appointment originalAppointment = new Appointment(
                doctor,
                originalPatient,
                LocalDateTime.now().plusDays(2),
                "Regular checkup"
        );

        Appointment shallowAppointment =
                originalAppointment.shallowCopy();

        Appointment deepAppointment =
                originalAppointment.deepCopy();

        System.out.println(
                "Shallow shares Doctor: " +
                        (originalAppointment.getDoctor()
                                == shallowAppointment.getDoctor())
        );

        System.out.println(
                "Deep shares Doctor: " +
                        (originalAppointment.getDoctor()
                                == deepAppointment.getDoctor())
        );

        System.out.println(
                "Shallow shares Patient: " +
                        (originalAppointment.getPatient()
                                == shallowAppointment.getPatient())
        );

        System.out.println(
                "Deep shares Patient: " +
                        (originalAppointment.getPatient()
                                == deepAppointment.getPatient())
        );

        System.out.println(
                "Deep shares MedicalRecord: " +
                        (originalAppointment.getPatient().getMedicalRecord()
                                == deepAppointment.getPatient()
                                .getMedicalRecord())
        );

        System.out.println("\n===== INDEPENDENCE TEST =====");

        originalAppointment.getPatient()
                .getMedicalRecord()
                .addCondition("Asthma");

        System.out.println(
                "Original appointment patient: " +
                        originalAppointment.getPatient().getMedicalHistory()
        );

        System.out.println(
                "Shallow appointment patient: " +
                        shallowAppointment.getPatient().getMedicalHistory()
        );

        System.out.println(
                "Deep appointment patient: " +
                        deepAppointment.getPatient().getMedicalHistory()
        );

        System.out.println("\n===== TEST COMPLETED =====");
    }
}
