
package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DoctorService implements Searchable<Doctor> {

    private final DataStore<Doctor> doctorStore;

    public DoctorService() {
        this.doctorStore = new DataStore<>();
    }

    public void addDoctor(Doctor doctor) {
        if (doctor == null) {
            throw new InvalidDataException("Doctor cannot be null.");
        }

        doctorStore.add(doctor.getId(), doctor);
        System.out.println("Doctor added successfully.");
    }

    @Override
    public Doctor searchById(int id) {
        return doctorStore.findById(id);
    }

    @Override
    public List<Doctor> searchByName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }

        return doctorStore.findAll().stream()
                .filter(doctor ->
                        doctor.getName().toLowerCase()
                                .contains(name.trim().toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Doctor> searchBySpecialization(Specialization specialization) {
        return doctorStore.findAll().stream()
                .filter(doctor -> doctor.getSpecialization() == specialization)
                .collect(Collectors.toList());
    }

    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(doctorStore.findAll());
    }

    public void updateDoctor(int id, Doctor updatedDoctor) {
        if (updatedDoctor == null) {
            throw new InvalidDataException("Updated doctor cannot be null.");
        }

        if (!doctorStore.exists(id)) {
            throw new InvalidDataException("Doctor not found with ID: " + id);
        }

        doctorStore.update(id, updatedDoctor);
        System.out.println("Doctor updated successfully.");
    }

    public void removeDoctor(int id) {
        doctorStore.delete(id);
        System.out.println("Doctor removed successfully.");
    }

    public int getDoctorCount() {
        return doctorStore.size();
    }

    public void saveDoctorsToCsv() throws IOException {
        List<String> lines = new ArrayList<>();

        lines.add("id,name,age,email,phone,specialization,consultationFee,available");

        for (Doctor doctor : doctorStore.findAll()) {
            lines.add(CSVUtil.toCsvRow(
                    String.valueOf(doctor.getId()),
                    doctor.getName(),
                    String.valueOf(doctor.getAge()),
                    doctor.getEmail(),
                    doctor.getPhone(),
                    doctor.getSpecialization().name(),
                    doctor.getConsultationFee().toString(),
                    String.valueOf(doctor.isAvailable())
            ));
        }

        CSVUtil.writeLines(Constants.DOCTOR_FILE, lines);
        System.out.println("Doctors saved: " + doctorStore.size());
    }

    public void loadDoctorsFromCsv() throws IOException {

        System.out.println("\n===== LOADING DOCTORS =====");

        System.out.println("CSV path: " +
                java.nio.file.Paths.get(Constants.DOCTOR_FILE).toAbsolutePath());

        List<String> lines = CSVUtil.readLines(Constants.DOCTOR_FILE);

        System.out.println("Lines found in CSV: " + lines.size());

        if (lines.isEmpty()) {
            System.out.println("No doctor records found.");
            return;
        }

        int loadedCount = 0;

        for (int i = 1; i < lines.size(); i++) {

            String[] values = CSVUtil.parseCsvRow(lines.get(i));

            if (values.length != 8) {
                System.out.println("Invalid record: " + lines.get(i));
                continue;
            }

            try {
                int id = Integer.parseInt(values[0].trim());
                String name = values[1].trim();
                int age = Integer.parseInt(values[2].trim());
                String email = values[3].trim();
                String phone = values[4].trim();

                Specialization specialization =
                        Specialization.valueOf(values[5].trim());

                BigDecimal consultationFee =
                        new BigDecimal(values[6].trim());

                boolean available =
                        Boolean.parseBoolean(values[7].trim());

                if (doctorStore.exists(id)) {
                    System.out.println("Skipping duplicate doctor ID: " + id);
                    continue;
                }

                Doctor doctor = new Doctor(
                        id,
                        name,
                        age,
                        email,
                        phone,
                        specialization,
                        consultationFee
                );

                doctor.setAvailable(available);
                doctorStore.add(id, doctor);

                loadedCount++;

                System.out.println("Loaded: " + name + " (ID: " + id + ")");

            } catch (RuntimeException exception) {
                System.out.println(
                        "Could not load record: " + exception.getMessage()
                );
            }
        }

        System.out.println("Doctors loaded successfully: " + loadedCount);
        System.out.println("Total doctors in storage: " + doctorStore.size());
    }

    public void testDoctorStorage() {
        System.out.println("Total doctors: " + doctorStore.size());

        for (Doctor doctor : doctorStore.findAll()) {
            doctor.displayDetails();
        }
    }
}
