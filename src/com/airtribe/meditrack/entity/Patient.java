
package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.exception.InvalidDataException;

import com.airtribe.meditrack.util.IdGenerator;
public class Patient extends Person implements Cloneable {

    private String bloodGroup;
    private final MedicalRecord medicalRecord;

    // Constructor with automatically generated ID.
    public Patient(String name, int age, String email, String phone,
                   String bloodGroup, String medicalHistory) {
        this(
                IdGenerator.generateId(),
                name,
                age,
                email,
                phone,
                bloodGroup,
                new MedicalRecord(medicalHistory)
        );
    }

    // Constructor accepting a MedicalRecord.
    public Patient(int id, String name, int age, String email,
                   String phone, String bloodGroup,
                   MedicalRecord medicalRecord) {

        super(id, name, age, email, phone);

        setBloodGroup(bloodGroup);

        this.medicalRecord = medicalRecord == null
                ? new MedicalRecord()
                : medicalRecord;
    }

    // Copy constructor.
    private Patient(Patient original, boolean deepCopy) {

        super(
                original.getId(),
                original.getName(),
                original.getAge(),
                original.getEmail(),
                original.getPhone()
        );

        this.bloodGroup = original.bloodGroup;

        this.medicalRecord = deepCopy
                ? new MedicalRecord(original.medicalRecord)
                : original.medicalRecord;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }

    // Compatibility method for existing code.
    public String getMedicalHistory() {
        return medicalRecord.toString();
    }

    public void setBloodGroup(String bloodGroup) {

        if (bloodGroup == null ||
                !bloodGroup.trim().matches("(?i)(A|B|AB|O)[+-]")) {

            throw new InvalidDataException(
                    "Invalid blood group. Examples: A+, O-, AB+."
            );
        }

        this.bloodGroup = bloodGroup.trim().toUpperCase();
    }

    public void setMedicalHistory(String medicalHistory) {

        medicalRecord.clearConditions();

        if (medicalHistory == null ||
                medicalHistory.trim().isEmpty()) {

            medicalRecord.addCondition(
                    "No known medical history"
            );

        } else {
            medicalRecord.addCondition(medicalHistory.trim());
        }
    }

    public void updateMedicalHistory(String newHistory) {
        setMedicalHistory(newHistory);
        System.out.println("Medical history updated successfully.");
    }

    // Shallow copy: shares the original MedicalRecord.
    public Patient shallowCopy() {
        return new Patient(this, false);
    }

    // Deep copy: creates a separate MedicalRecord.
    public Patient deepCopy() {
        return new Patient(this, true);
    }

    @Override
    public Patient clone() {
        return deepCopy();
    }

    @Override
    public void displayDetails() {

        System.out.println("===== PATIENT DETAILS =====");
        System.out.println("Patient ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + getPhone());
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Medical History: " + medicalRecord);
    }
}
