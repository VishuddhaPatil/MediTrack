
package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.MedicalRecord;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PatientService implements Searchable<Patient> {

    private final DataStore<Patient> patientStore;

    public PatientService() {
        this.patientStore = new DataStore<>();
    }

    // Add patient
    public void addPatient(Patient patient) {
        if (patient == null) {
            throw new InvalidDataException(
                    "Patient cannot be null."
            );
        }

        patientStore.add(patient.getId(), patient);
        System.out.println("Patient added successfully.");
    }

    // Search patient by ID
    @Override
    public Patient searchById(int id) {
        return patientStore.findById(id);
    }

    // Search patients by name
    @Override
    public List<Patient> searchByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }

        return patientStore.findAll()
                .stream()
                .filter(patient ->
                        patient.getName().equalsIgnoreCase(name.trim()))
                .collect(Collectors.toList());
    }

    // Search patients by ID (overloaded)
    public Patient searchPatient(int id) {
        return searchById(id);
    }

    // Search patients by name (overloaded)
    public List<Patient> searchPatient(String name) {
        return searchByName(name);
    }

    // Search patients by age (overloaded)
    public List<Patient> searchPatient(int age, boolean exactAge) {
        return patientStore.findAll()
                .stream()
                .filter(patient -> exactAge
                        ? patient.getAge() == age
                        : patient.getAge() >= age)
                .collect(Collectors.toList());
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        return patientStore.findAll();
    }

    // Update patient using patient's own ID
    public void updatePatient(Patient updatedPatient) {
        if (updatedPatient == null) {
            throw new InvalidDataException(
                    "Updated patient cannot be null."
            );
        }

        updatePatient(updatedPatient.getId(), updatedPatient);
    }

    // Update patient using explicit ID
    public void updatePatient(int id, Patient updatedPatient) {
        if (updatedPatient == null) {
            throw new InvalidDataException(
                    "Updated patient cannot be null."
            );
        }

        if (!patientStore.exists(id)) {
            throw new InvalidDataException(
                    "Patient with ID " + id + " does not exist."
            );
        }

        if (updatedPatient.getId() != id) {
            throw new InvalidDataException(
                    "Updated patient ID must match the existing ID."
            );
        }

        patientStore.update(id, updatedPatient);
        System.out.println("Patient updated successfully.");
    }

    // Remove patient
    public boolean removePatient(int id) {
        boolean removed = patientStore.delete(id);

        if (removed) {
            System.out.println("Patient removed successfully.");
        } else {
            System.out.println("Patient not found.");
        }

        return removed;
    }

    // Get patient count
    public int getPatientCount() {
        return patientStore.size();
    }

    // Save patients to CSV
    public void savePatientsToCsv() throws IOException {
        List<String> lines = new ArrayList<>();

        lines.add(
                "id,name,age,email,phone,bloodGroup,medicalHistory"
        );

        for (Patient patient : getAllPatients()) {
            String line = CSVUtil.toCsvRow(
                    String.valueOf(patient.getId()),
                    patient.getName(),
                    String.valueOf(patient.getAge()),
                    patient.getEmail(),
                    patient.getPhone(),
                    patient.getBloodGroup(),
                    patient.getMedicalHistory()
            );

            lines.add(line);
        }

        CSVUtil.writeLines(Constants.PATIENT_FILE, lines);

        System.out.println(
                "Patient records saved successfully."
        );
    }

    // Load patients from CSV
    public void loadPatientsFromCsv() throws IOException {
        List<String> lines =
                CSVUtil.readLines(Constants.PATIENT_FILE);

        if (lines.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }

        int loadedCount = 0;

        // Skip CSV header
        for (int i = 1; i < lines.size(); i++) {
            String[] values =
                    CSVUtil.parseCsvRow(lines.get(i));

            if (values.length != 7) {
                System.out.println(
                        "Skipping invalid patient record: "
                                + lines.get(i)
                );
                continue;
            }

            try {
                int id = Integer.parseInt(values[0]);
                String name = values[1];
                int age = Integer.parseInt(values[2]);
                String email = values[3];
                String phone = values[4];
                String bloodGroup = values[5];
                String medicalHistory = values[6];

                // Avoid duplicate patient IDs
                if (patientStore.exists(id)) {
                    continue;
                }

                Patient patient = new Patient(
                        id,
                        name,
                        age,
                        email,
                        phone,
                        bloodGroup,
                        new MedicalRecord(medicalHistory)
                );

                patientStore.add(id, patient);
                loadedCount++;

            } catch (RuntimeException exception) {
                System.out.println(
                        "Skipping invalid patient record: "
                                + exception.getMessage()
                );
            }
        }

        System.out.println(
                loadedCount + " patient record(s) loaded successfully."
        );
    }
}
