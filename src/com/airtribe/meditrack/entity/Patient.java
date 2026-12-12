
package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.IdGenerator;

/**
 * Represents a patient registered with MediTrack.
 *
 * <p>A Patient inherits personal information from Person and maintains
 * blood group and medical record information. It supports shallow
 * copying, deep copying, and cloning.</p>
 *
 * @author MediTrack
 * @version 1.0
 */
public class Patient extends Person implements Cloneable {

    /** Blood group of the patient. */
    private String bloodGroup;

    /** Medical record containing the patient's medical history. */
    private final MedicalRecord medicalRecord;

    /**
     * Creates a patient with an automatically generated ID.
     *
     * @param name patient's name
     * @param age patient's age
     * @param email patient's email address
     * @param phone patient's phone number
     * @param bloodGroup patient's blood group
     * @param medicalHistory patient's medical history
     */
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

    /**
     * Creates a patient using an existing ID and MedicalRecord.
     *
     * @param id patient's unique ID
     * @param name patient's name
     * @param age patient's age
     * @param email patient's email address
     * @param phone patient's phone number
     * @param bloodGroup patient's blood group
     * @param medicalRecord patient's medical record
     */
    public Patient(int id, String name, int age, String email,
                   String phone, String bloodGroup,
                   MedicalRecord medicalRecord) {

        super(id, name, age, email, phone);
        IdGenerator.ensureAtLeast(id);

        setBloodGroup(bloodGroup);

        this.medicalRecord = medicalRecord == null
                ? new MedicalRecord()
                : medicalRecord;
    }

    /**
     * Copy constructor used to create shallow or deep copies.
     *
     * @param original patient whose details will be copied
     * @param deepCopy true to create a separate MedicalRecord;
     *                 false to share the original MedicalRecord
     */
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

    /**
     * Returns the patient's blood group.
     *
     * @return patient's blood group
     */
    public String getBloodGroup() {
        return bloodGroup;
    }

    /**
     * Returns the patient's medical record.
     *
     * @return patient's MedicalRecord
     */
    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }

    /**
     * Returns the patient's medical history as a string.
     *
     * @return medical history
     */
    public String getMedicalHistory() {
        return medicalRecord.toString();
    }

    /**
     * Updates the patient's blood group after validation.
     *
     * @param bloodGroup new blood group
     * @throws InvalidDataException if the blood group format is invalid
     */
    public void setBloodGroup(String bloodGroup) {

        if (bloodGroup == null ||
                !bloodGroup.trim().matches("(?i)(A|B|AB|O)[+-]")) {

            throw new InvalidDataException(
                    "Invalid blood group. Examples: A+, O-, AB+."
            );
        }

        this.bloodGroup = bloodGroup.trim().toUpperCase();
    }

    /**
     * Replaces the patient's existing medical history.
     *
     * @param medicalHistory new medical history
     */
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

    /**
     * Updates the patient's medical history and displays confirmation.
     *
     * @param newHistory updated medical history
     */
    public void updateMedicalHistory(String newHistory) {
        setMedicalHistory(newHistory);
        System.out.println("Medical history updated successfully.");
    }

    /**
     * Creates a shallow copy of this patient.
     *
     * <p>The copied patient shares the same MedicalRecord object
     * as the original patient.</p>
     *
     * @return shallow copy of this patient
     */
    public Patient shallowCopy() {
        return new Patient(this, false);
    }

    /**
     * Creates a deep copy of this patient.
     *
     * <p>The copied patient receives an independent MedicalRecord object.</p>
     *
     * @return deep copy of this patient
     */
    public Patient deepCopy() {
        return new Patient(this, true);
    }

    /**
     * Creates a deep clone of this patient.
     *
     * @return cloned patient with an independent MedicalRecord
     */
    @Override
    public Patient clone() {
        return deepCopy();
    }

    /**
     * Displays the patient's complete details.
     * Overrides the displayDetails() method from Person.
     */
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
