
package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;

import java.util.List;

public interface DoctorRecommendationStrategy {

    List<Doctor> recommend(
            List<Doctor> doctors,
            Specialization specialization
    );
}
