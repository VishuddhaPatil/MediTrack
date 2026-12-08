
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;

import java.math.BigDecimal;

public class ServiceTest {

    public static void main(String[] args) {

        System.out.println("===== MEDITrack SERVICE TEST =====");

        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();

        // Create doctors.
        Doctor doctor1 = new Doctor(
                "Dr. Sharma", 42,
                "sharma@meditrack.com", "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800.00")
        );

        Doctor doctor2 = new Doctor(
                "Dr. Mehta", 38,
                "mehta@meditrack.com", "9876543212",
                Specialization.DERMATOLOGY,
                new BigDecimal("600.00")
        );

        // Create patients.
        Patient patient1 = new Patient(
                "Rahul Patil", 28,
                "rahul@gmail.com", "9876543211",
                "O+", "Diabetes"
        );

        Patient patient2 = new Patient(
                "Priya Sharma", 28,
                "priya@gmail.com", "9876543213",
                "A+", "Asthma"
        );

        Patient patient3 = new Patient(
                "Amit Kumar", 35,
                "amit@gmail.com", "9876543214",
                "B+", "No known history"
        );

        // Register doctors.
        doctorService.addDoctor(doctor1);
        doctorService.addDoctor(doctor2);

        // Register patients.
        patientService.addPatient(patient1);
        patientService.addPatient(patient2);
        patientService.addPatient(patient3);

        System.out.println("\n===== SEARCH TESTS =====");

        System.out.println(
                "Doctor by ID: " +
                        doctorService.searchById(doctor1.getId()).getName()
        );

        System.out.println(
                "Doctors by specialization: " +
                        doctorService.searchBySpecialization(
                                Specialization.CARDIOLOGY
                        ).size()
        );

        System.out.println(
                "Patient by ID: " +
                        patientService.searchPatient(patient1.getId()).getName()
        );

        System.out.println(
                "Patients by name: " +
                        patientService.searchPatient("Rahul").size()
        );

        System.out.println(
                "Patients exactly age 28: " +
                        patientService.searchPatient(28, true).size()
        );

        System.out.println("\n===== UPDATE TEST =====");

        patient1.setAge(29);
        patientService.updatePatient(patient1);

        System.out.println(
                "Updated patient age: " +
                        patientService.searchPatient(patient1.getId()).getAge()
        );

        System.out.println("\n===== DELETE TEST =====");

        doctorService.removeDoctor(doctor2.getId());

        System.out.println(
                "Remaining doctors: " + doctorService.getDoctorCount()
        );

        System.out.println("\n===== FINAL COUNTS =====");

        System.out.println(
                "Doctors: " + doctorService.getDoctorCount()
        );

        System.out.println(
                "Patients: " + patientService.getPatientCount()
        );

        System.out.println("===== TEST COMPLETED =====");
    }
}
