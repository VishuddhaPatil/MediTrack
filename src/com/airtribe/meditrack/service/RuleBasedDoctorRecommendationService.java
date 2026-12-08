
package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.strategy.LowestFeeRecommendationStrategy;

import java.math.BigDecimal;
import java.util.List;

public class RuleBasedDoctorRecommendationService {

    private final LowestFeeRecommendationStrategy strategy =
            new LowestFeeRecommendationStrategy();

    public List<Doctor> recommendDoctors(
            List<Doctor> doctors,
            Specialization requiredSpecialization,
            BigDecimal maximumBudget) {

        if (doctors == null || requiredSpecialization == null) {
            throw new IllegalArgumentException(
                    "Doctors and specialization are required."
            );
        }

        if (maximumBudget != null && maximumBudget.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Maximum budget must be greater than zero."
            );
        }

        // Rule 1: Match specialization.
        // Rule 2: Only recommend doctors within the patient's budget.
        List<Doctor> suitableDoctors = strategy.recommend(
                doctors,
                requiredSpecialization
        );

        if (maximumBudget != null) {
            suitableDoctors = suitableDoctors.stream()
                    .filter(doctor ->
                            doctor.getConsultationFee()
                                    .compareTo(maximumBudget) <= 0)
                    .toList();
        }

        // Rule 3: Lowest-fee doctors are recommended first.
        return suitableDoctors;
    }
}
