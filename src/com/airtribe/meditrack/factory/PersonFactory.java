
package com.airtribe.meditrack.factory;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Specialization;

import java.math.BigDecimal;

public final class PersonFactory {

    private PersonFactory() {
        throw new UnsupportedOperationException(
                "PersonFactory cannot be instantiated."
        );
    }

    // Factory method for creating doctors.
    public static Doctor createDoctor(
            String name,
            int age,
            String email,
            String phone,
            Specialization specialization,
            BigDecimal consultationFee) {

        System.out.println("Factory: Creating Doctor...");

        return new Doctor(
                name,
                age,
                email,
                phone,
                specialization,
                consultationFee
        );
    }

    // Factory method for creating patients.
    public static Patient createPatient(
            String name,
            int age,
            String email,
            String phone,
            String bloodGroup,
            String medicalHistory) {

        System.out.println("Factory: Creating Patient...");

        return new Patient(
                name,
                age,
                email,
                phone,
                bloodGroup,
                medicalHistory
        );
    }
}
