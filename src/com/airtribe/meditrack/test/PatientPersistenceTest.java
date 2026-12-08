 package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.service.PatientService;

import java.io.IOException;

    public class PatientPersistenceTest {

        public static void main(String[] args) throws IOException {


                     PatientService service = new PatientService();

            Patient patient = new Patient(
                    "Test Patient",
                    30,
                    "testpatient@example.com",
                    "9876543210",
                    "O+",
                    "No known allergies"
            );

            service.addPatient(patient);

            service.savePatientsToCsv();

            PatientService newService = new PatientService();

            newService.loadPatientsFromCsv();

            System.out.println("Loaded patient count: "
                    + newService.getPatientCount());

            Patient loaded = newService.searchById(patient.getId());

            if (loaded != null) {
                loaded.displayDetails();
                System.out.println("PATIENT PERSISTENCE TEST PASSED");
            } else {
                System.out.println("PATIENT PERSISTENCE TEST FAILED");
            }
        }
    }
