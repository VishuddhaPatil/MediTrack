
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.DoctorRecommendationService;
import com.airtribe.meditrack.strategy.*;

import java.math.BigDecimal;
import java.util.List;

public class StrategyTest {

    public static void main(String[] args) {

        System.out.println("========== STRATEGY PATTERN TEST ==========");

        // Create sample doctors.
        Doctor doctor1 = new Doctor(
                "Dr. Amit Sharma", 40,
                "amit@test.com", "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800")
        );

        Doctor doctor2 = new Doctor(
                "Dr. Neha Verma", 35,
                "neha@test.com", "9876543211",
                Specialization.DERMATOLOGY,
                new BigDecimal("500")
        );

        Doctor doctor3 = new Doctor(
                "Dr. Raj Mehta", 45,
                "raj@test.com", "9876543212",
                Specialization.CARDIOLOGY,
                new BigDecimal("600")
        );

        List<Doctor> doctors =
                List.of(doctor1, doctor2, doctor3);

        DoctorRecommendationService recommendationService =
                new DoctorRecommendationService(
                        new SpecializationRecommendationStrategy()
                );

        // Strategy 1: Specialization-based recommendations.
        System.out.println("\n--- CARDIOLOGY RECOMMENDATIONS ---");

        List<Doctor> cardiologists =
                recommendationService.recommendDoctors(
                        doctors,
                        Specialization.CARDIOLOGY
                );

        cardiologists.forEach(doctor ->
                System.out.println(
                        doctor.getName() + " - " +
                                doctor.getSpecialization()
                )
        );

        // Change strategy at runtime.
        recommendationService.setStrategy(
                new LowestFeeRecommendationStrategy()
        );

        // Strategy 2: Lowest consultation fee.
        System.out.println("\n--- DOCTORS SORTED BY LOWEST FEE ---");

        List<Doctor> affordableDoctors =
                recommendationService.recommendDoctors(
                        doctors,
                        null
                );

        affordableDoctors.forEach(doctor ->
                System.out.println(
                        doctor.getName() + " - Rs. " +
                                doctor.getConsultationFee()
                )
        );

        if (cardiologists.size() == 2 &&
                affordableDoctors.size() == 3 &&
                affordableDoctors.get(0).getId() == doctor2.getId()) {

            System.out.println("\nStrategy test PASSED!");

        } else {
            System.out.println("\nStrategy test FAILED!");
        }
    }
}
