
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.util.SerializationUtil;

public class SerializationTest {

    public static void main(String[] args) {

        try {
            // Create a patient.
            Patient originalPatient = new Patient(
                    "Serialization Test",
                    30,
                    "serialization@test.com",
                    "9876543210",
                    "O+",
                    "No known allergies"
            );

            // Save the patient object.
            SerializationUtil.saveObject(
                    "data/patient-object.ser",
                    originalPatient
            );

            System.out.println("Patient serialized successfully!");

            // Restore the patient object.
            Patient restoredPatient = (Patient)
                    SerializationUtil.loadObject(
                            "data/patient-object.ser"
                    );

            System.out.println("\nRestored Patient Details:");

            restoredPatient.displayDetails();

            // Verify restored data.
            if (originalPatient.getId() ==
                    restoredPatient.getId()
                    && originalPatient.getName().equals(
                    restoredPatient.getName())) {

                System.out.println(
                        "\nSerialization test PASSED!"
                );

            } else {
                System.out.println(
                        "\nSerialization test FAILED!"
                );
            }

        } catch (Exception e) {
            System.out.println(
                    "Serialization error: " + e.getMessage()
            );
            e.printStackTrace();
        }
    }
}
