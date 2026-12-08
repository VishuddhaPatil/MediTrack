
package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;

import java.util.List;
import java.util.stream.Collectors;

public class SpecializationRecommendationStrategy
        implements DoctorRecommendationStrategy {

    @Override
    public List<Doctor> recommend(
            List<Doctor> doctors,
            Specialization specialization) {

        if (doctors == null || specialization == null) {
            return List.of();
        }

        return doctors.stream()
                .filter(Doctor::isAvailable)
                .filter(doctor ->
                        doctor.getSpecialization() == specialization)
                .collect(Collectors.toList());
    }
}
