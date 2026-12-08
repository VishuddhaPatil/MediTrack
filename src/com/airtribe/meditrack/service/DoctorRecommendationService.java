
package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.strategy.DoctorRecommendationStrategy;

import java.util.List;

public class DoctorRecommendationService {

    private DoctorRecommendationStrategy strategy;

    public DoctorRecommendationService(
            DoctorRecommendationStrategy strategy) {
        setStrategy(strategy);
    }

    public void setStrategy(DoctorRecommendationStrategy strategy) {

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Recommendation strategy cannot be null."
            );
        }

        this.strategy = strategy;
    }

    public List<Doctor> recommendDoctors(
            List<Doctor> doctors,
            Specialization specialization) {

        return strategy.recommend(doctors, specialization);
    }
}
