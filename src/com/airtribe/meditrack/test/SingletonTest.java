
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.util.HospitalConfiguration;

public class SingletonTest {

    public static void main(String[] args) {

        System.out.println("========== SINGLETON TEST ==========");

        // Get the first instance.
        HospitalConfiguration config1 =
                HospitalConfiguration.getInstance();

        // Get the second instance.
        HospitalConfiguration config2 =
                HospitalConfiguration.getInstance();

        // Verify both references point to the same object.
        System.out.println(
                "\nAre both instances identical? " +
                        (config1 == config2)
        );

        // Update through the first reference.
        config1.setHospitalName("MediTrack Healthcare Centre");

        // Read through the second reference.
        System.out.println(
                "Updated hospital name through second instance: " +
                        config2.getHospitalName()
        );

        config1.displayConfiguration();

        if (config1 == config2 &&
                config2.getHospitalName().equals(
                        "MediTrack Healthcare Centre")) {

            System.out.println("\nSingleton test PASSED!");

        } else {
            System.out.println("\nSingleton test FAILED!");
        }
    }
}
