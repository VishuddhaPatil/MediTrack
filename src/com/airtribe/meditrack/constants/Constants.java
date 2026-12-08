
package com.airtribe.meditrack.constants;

public final class Constants {

    // Application information
    public static final String HOSPITAL_NAME = "MediTrack";
    public static final String APP_VERSION = "1.0.0";

    // Billing configuration
    public static final double TAX_RATE = 0.18;

    // Data file paths
    public static final String DATA_DIRECTORY = "data/";
    public static final String PATIENT_FILE =
            DATA_DIRECTORY + "patients.csv";
    public static final String DOCTOR_FILE =
            DATA_DIRECTORY + "doctors.csv";
    public static final String APPOINTMENT_FILE =
            DATA_DIRECTORY + "appointments.csv";

    // Private constructor prevents object creation
    private Constants() {
        throw new UnsupportedOperationException(
                "Constants class cannot be instantiated"
        );
    }
}
