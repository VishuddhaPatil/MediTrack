
package com.airtribe.meditrack.util;

public final class HospitalConfiguration {

    // One eagerly created instance.
    private static final HospitalConfiguration INSTANCE =
            new HospitalConfiguration();

    private String hospitalName;
    private String hospitalAddress;
    private String contactNumber;

    // Private constructor prevents external object creation.
    private HospitalConfiguration() {
        hospitalName = "MediTrack Hospital";
        hospitalAddress = "Nagpur, Maharashtra";
        contactNumber = "9876543210";

        System.out.println(
                "HospitalConfiguration instance initialized."
        );
    }

    // Global access point.
    public static HospitalConfiguration getInstance() {
        return INSTANCE;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        if (hospitalName == null || hospitalName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Hospital name cannot be empty."
            );
        }

        this.hospitalName = hospitalName.trim();
    }

    public String getHospitalAddress() {
        return hospitalAddress;
    }

    public void setHospitalAddress(String hospitalAddress) {
        if (hospitalAddress == null ||
                hospitalAddress.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Hospital address cannot be empty."
            );
        }

        this.hospitalAddress = hospitalAddress.trim();
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null ||
                !contactNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException(
                    "Contact number must contain 10 digits."
            );
        }

        this.contactNumber = contactNumber;
    }

    public void displayConfiguration() {
        System.out.println("\n========== HOSPITAL CONFIGURATION ==========");
        System.out.println("Hospital: " + hospitalName);
        System.out.println("Address: " + hospitalAddress);
        System.out.println("Contact: " + contactNumber);
    }
}
