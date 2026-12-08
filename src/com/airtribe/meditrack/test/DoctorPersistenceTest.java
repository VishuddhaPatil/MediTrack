
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.service.DoctorService;

import java.io.IOException;
import java.math.BigDecimal;

public class DoctorPersistenceTest {

    public static void main(String[] args) throws IOException {

        DoctorService service = new DoctorService();

        // Create a test doctor
        Doctor doctor = new Doctor(
                "Dr. Rahul Sharma",
                42,
                "rahul@example.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800.00")
        );

        doctor.setAvailable(false);

        service.addDoctor(doctor);

        // Save doctor
        service.saveDoctorsToCsv();

        // Create a fresh service to test loading
        DoctorService newService = new DoctorService();

        newService.loadDoctorsFromCsv();

        // Verify loaded doctor
        Doctor loadedDoctor = newService.searchById(
                doctor.getId()
        );

        if (loadedDoctor != null
                && loadedDoctor.getName().equals("Dr. Rahul Sharma")
                && loadedDoctor.getSpecialization()
                == Specialization.CARDIOLOGY
                && loadedDoctor.getConsultationFee()
                .compareTo(new BigDecimal("800.00")) == 0
                && !loadedDoctor.isAvailable()) {

            System.out.println("DOCTOR PERSISTENCE TEST PASSED");

            loadedDoctor.displayDetails();

        } else {
            System.out.println("DOCTOR PERSISTENCE TEST FAILED");
        }

        System.out.println(
                "Loaded doctor count: " +
                        newService.getDoctorCount()
        );
    }
}
