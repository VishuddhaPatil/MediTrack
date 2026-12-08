
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.service.RuleBasedDoctorRecommendationService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class RuleBasedDoctorRecommendationTest {

    public static void main(String[] args) {

        System.out.println("========== RULE-BASED DOCTOR RECOMMENDATION TEST ==========");

        Doctor doctor1 = new Doctor(
                "Dr. Amit Sharma",
                40,
                "amit@example.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800")
        );

        Doctor doctor2 = new Doctor(
                "Dr. Neha Verma",
                35,
                "neha@example.com",
                "9876543211",
                Specialization.DERMATOLOGY,
                new BigDecimal("500")
        );

        Doctor doctor3 = new Doctor(
                "Dr. Raj Mehta",
                45,
                "raj@example.com",
                "9876543212",
                Specialization.CARDIOLOGY,
                new BigDecimal("600")
        );

        Doctor doctor4 = new Doctor(
                "Dr. Karan Shah",
                42,
                "karan@example.com",
                "9876543213",
                Specialization.CARDIOLOGY,
                new BigDecimal("1200")
        );

        // Mark one doctor unavailable.
        doctor4.setAvailable(false);

        List<Doctor> doctors = new ArrayList<>();
        doctors.add(doctor1);
        doctors.add(doctor2);
        doctors.add(doctor3);
        doctors.add(doctor4);

        RuleBasedDoctorRecommendationService recommendationService =
                new RuleBasedDoctorRecommendationService();

        // Patient needs cardiology and has a budget of Rs. 800.
        List<Doctor> recommendations =
                recommendationService.recommendDoctors(
                        doctors,
                        Specialization.CARDIOLOGY,
                        new BigDecimal("800")
                );

        System.out.println("\nRecommended doctors:");

        for (Doctor doctor : recommendations) {
            System.out.println(
                    doctor.getName()
                            + " - "
                            + doctor.getSpecialization()
                            + " - Rs. "
                            + doctor.getConsultationFee()
            );
        }

        System.out.println("\n--- VERIFICATION ---");

        if (recommendations.size() == 2
                && recommendations.get(0).getConsultationFee()
                .compareTo(new BigDecimal("600")) == 0
                && recommendations.get(1).getConsultationFee()
                .compareTo(new BigDecimal("800")) == 0) {

            System.out.println("Specialization matching: PASSED");
            System.out.println("Budget filtering: PASSED");
            System.out.println("Availability filtering: PASSED");
            System.out.println("Fee sorting: PASSED");

            System.out.println("\nRule-based recommendation test PASSED!");

        } else {
            System.out.println("Rule-based recommendation test FAILED!");
        }
    }
}
