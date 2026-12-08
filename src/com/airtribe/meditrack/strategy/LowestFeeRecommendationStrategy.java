package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class LowestFeeRecommendationStrategy
        implements com.airtribe.meditrack.strategy.DoctorRecommendationStrategy {

    @Override
    public List<Doctor> recommend(
            List<Doctor> doctors,
            Specialization specialization) {

        if (doctors == null) {
            return List.of();
        }

        return doctors.stream()
                .filter(Doctor::isAvailable)
                .filter(doctor ->
                        specialization == null ||
                                doctor.getSpecialization() == specialization)
                .sorted(Comparator.comparing(
                        Doctor::getConsultationFee
                ))
                .collect(Collectors.toList());
    }
}
