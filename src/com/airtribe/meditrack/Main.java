
package com.airtribe.meditrack;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.strategy.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

/**
 * Main entry point for the MediTrack Hospital Management System.
 *
 * <p>Provides a console-based menu for managing doctors, patients,
 * appointments, billing, data persistence, and recommendations.</p>
 *
 * @author Vishuddha Patil
 * @version 1.0
 */
public class Main {

    /** Scanner used to read console input. */
    private static final Scanner scanner = new Scanner(System.in);

    /** Shared doctor management service. */
    private static final DoctorService doctorService =
            new DoctorService();

    /** Shared patient management service. */
    private static final PatientService patientService =
            new PatientService();

    /** Shared appointment management service. */
    private static final AppointmentService appointmentService =
            new AppointmentService();

    /** Service that provides rule-based doctor recommendations. */
    private static final RuleBasedDoctorRecommendationService
            recommendationService =
            new RuleBasedDoctorRecommendationService();

    /** Service that suggests available appointment slots. */
    private static final AppointmentSlotSuggestionService
            slotSuggestionService =
            new AppointmentSlotSuggestionService();

    /** Subject used to notify appointment observers. */
    private static final AppointmentSubject appointmentSubject =
            new AppointmentSubject();

    /** Date and time format accepted by the appointment booking menu. */
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    /**
     * Registers patient and doctor notification observers.
     */
    static {
        appointmentSubject.addObserver(
                new PatientNotificationObserver()
        );

        appointmentSubject.addObserver(
                new DoctorNotificationObserver()
        );
    }

    /**
     * Starts the MediTrack application.
     *
     * <p>Displays application information, optionally loads saved records,
     * and starts the interactive console menu.</p>
     *
     * @param args command-line arguments; use --loadData to load saved records
     */
    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("          WELCOME TO MEDITrack");
        System.out.println("======================================");

        System.out.println("Java Version: "
                + System.getProperty("java.version"));

        System.out.println("Java Vendor: "
                + System.getProperty("java.vendor"));

        System.out.println("Working Directory: "
                + System.getProperty("user.dir"));

        if (args.length > 0 &&
                args[0].equalsIgnoreCase("--loadData")) {
            loadData();
        }

        runMenu();
    }

    /**
     * Loads doctor, patient, and appointment records from CSV files.
     */
    private static void loadData() {

        System.out.println("\n========== LOADING DATA ==========");

        try {
            doctorService.loadDoctorsFromCsv();
            patientService.loadPatientsFromCsv();

            appointmentService.loadAppointmentsFromCsv(
                    doctorService,
                    patientService
            );

            System.out.println("\nData loading completed!");

            System.out.println("Doctors loaded: "
                    + doctorService.getAllDoctors().size());

            System.out.println("Patients loaded: "
                    + patientService.getAllPatients().size());

            System.out.println("Appointments loaded: "
                    + appointmentService.getAllAppointments().size());

        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Displays the main menu and processes user selections.
     *
     * <p>The menu continues until the user selects the exit option.
     * All records are saved before the application exits.</p>
     */
    private static void runMenu() {

        boolean running = true;

        while (running) {

            System.out.println("\n======================================");
            System.out.println("             MEDITrack MENU");
            System.out.println("======================================");

            System.out.println("1.  Add Doctor");
            System.out.println("2.  View All Doctors");
            System.out.println("3.  Add Patient");
            System.out.println("4.  View All Patients");
            System.out.println("5.  Book Appointment");
            System.out.println("6.  View All Appointments");
            System.out.println("7.  Cancel Appointment");
            System.out.println("8.  Complete Appointment");
            System.out.println("9.  Generate Bill");
            System.out.println("10. Save All Data");
            System.out.println("11. Recommend Doctors");
            System.out.println("12. Suggest Appointment Slots");
            System.out.println("0.  Exit");

            System.out.print("\nEnter your choice: ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {

                    case "1":
                        addDoctor();
                        break;

                    case "2":
                        viewDoctors();
                        break;

                    case "3":
                        addPatient();
                        break;

                    case "4":
                        viewPatients();
                        break;

                    case "5":
                        bookAppointment();
                        break;

                    case "6":
                        viewAppointments();
                        break;

                    case "7":
                        cancelAppointment();
                        break;

                    case "8":
                        completeAppointment();
                        break;

                    case "9":
                        generateBill();
                        break;

                    case "10":
                        saveAllData();
                        break;

                    case "11":
                        recommendDoctors();
                        break;

                    case "12":
                        suggestAppointmentSlots();
                        break;

                    case "0":
                        saveAllData();
                        running = false;

                        System.out.println(
                                "\nThank you for using MediTrack!"
                        );
                        break;

                    default:
                        System.out.println(
                                "Invalid choice. Please try again."
                        );
                }

            } catch (Exception e) {
                System.out.println(
                        "\nOperation failed: " + e.getMessage()
                );
                e.printStackTrace();
            }
        }

        scanner.close();
    }

    /**
     * Collects doctor information and registers a new doctor.
     */
    private static void addDoctor() {

        System.out.println("\n========== ADD DOCTOR ==========");

        System.out.print("Enter doctor name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.println("\nAvailable Specializations:");

        for (Specialization specialization : Specialization.values()) {
            System.out.println("- " + specialization);
        }

        System.out.print("Enter specialization: ");

        Specialization specialization =
                Specialization.valueOf(
                        scanner.nextLine().trim().toUpperCase()
                );

        System.out.print("Enter consultation fee: ");
        BigDecimal fee = new BigDecimal(scanner.nextLine());

        Doctor doctor = new Doctor(
                name,
                age,
                email,
                phone,
                specialization,
                fee
        );

        doctorService.addDoctor(doctor);

        System.out.println("\nDoctor added successfully!");
        System.out.println("Generated Doctor ID: " + doctor.getId());

        System.out.println("Doctors currently stored: "
                + doctorService.getDoctorCount());
    }

    /**
     * Retrieves and displays all registered doctors.
     */
    private static void viewDoctors() {

        System.out.println("\n========== DOCTOR LIST ==========");

        var doctors = doctorService.getAllDoctors();

        System.out.println("Doctors in storage: " + doctors.size());

        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }

        for (Doctor doctor : doctors) {
            doctor.displayDetails();
            System.out.println("--------------------------------");
        }
    }

    /**
     * Collects patient information and registers a new patient.
     */
    private static void addPatient() {

        System.out.println("\n========== ADD PATIENT ==========");

        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter blood group (e.g. A+, O-): ");
        String bloodGroup = scanner.nextLine();

        System.out.print("Enter medical history: ");
        String medicalHistory = scanner.nextLine();

        Patient patient = new Patient(
                name,
                age,
                email,
                phone,
                bloodGroup,
                medicalHistory
        );

        patientService.addPatient(patient);

        System.out.println("\nPatient added successfully!");
        System.out.println("Generated Patient ID: " + patient.getId());
    }

    /**
     * Retrieves and displays all registered patients.
     */
    private static void viewPatients() {

        System.out.println("\n========== PATIENT LIST ==========");

        var patients = patientService.getAllPatients();

        System.out.println("Total patients found: " + patients.size());

        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }

        for (Patient patient : patients) {
            patient.displayDetails();
            System.out.println("--------------------------------");
        }
    }

    /**
     * Books an appointment after validating the selected doctor and patient.
     *
     * <p>Accepts appointment date and time in yyyy-MM-dd HH:mm format.</p>
     */
    private static void bookAppointment() {

        System.out.println("\n========== BOOK APPOINTMENT ==========");

        System.out.print("Enter Doctor ID: ");
        int doctorId = Integer.parseInt(scanner.nextLine());

        Doctor doctor = doctorService.searchById(doctorId);

        if (doctor == null) {
            System.out.println("Doctor not found.");
            return;
        }

        System.out.print("Enter Patient ID: ");
        int patientId = Integer.parseInt(scanner.nextLine());

        Patient patient = patientService.searchById(patientId);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println("\nEnter appointment date and time.");
        System.out.println("Format: yyyy-MM-dd HH:mm");

        System.out.print("Date and time: ");

        LocalDateTime appointmentDateTime =
                LocalDateTime.parse(
                        scanner.nextLine(),
                        DATE_FORMAT
                );

        System.out.print("Enter appointment notes: ");
        String notes = scanner.nextLine();

        Appointment appointment =
                appointmentService.bookAppointment(
                        doctor,
                        patient,
                        appointmentDateTime,
                        notes
                );

        System.out.println("\nAppointment booked successfully!");
        System.out.println("Appointment ID: " + appointment.getId());
    }

    /**
     * Retrieves and displays all appointments.
     */
    private static void viewAppointments() {

        System.out.println("\n========== APPOINTMENT LIST ==========");

        var appointments = appointmentService.getAllAppointments();

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        for (Appointment appointment : appointments) {
            appointment.displayAppointmentDetails();
            System.out.println("--------------------------------");
        }
    }

    /**
     * Cancels an appointment and notifies registered observers.
     */
    private static void cancelAppointment() {

        System.out.println("\n========== CANCEL APPOINTMENT ==========");

        System.out.print("Enter Appointment ID: ");
        int appointmentId = Integer.parseInt(scanner.nextLine());

        Appointment appointment =
                appointmentService.getAppointmentById(appointmentId);

        if (appointment == null) {
            System.out.println("Appointment not found.");
            return;
        }

        appointmentService.cancelAppointment(appointmentId);

        System.out.println("Appointment cancelled successfully!");

        appointmentSubject.notifyObservers(
                appointment,
                "cancelled"
        );
    }

    /**
     * Marks an appointment as completed and notifies registered observers.
     */
    private static void completeAppointment() {

        System.out.println("\n========== COMPLETE APPOINTMENT ==========");

        System.out.print("Enter Appointment ID: ");
        int appointmentId = Integer.parseInt(scanner.nextLine());

        Appointment appointment =
                appointmentService.getAppointmentById(appointmentId);

        if (appointment == null) {
            System.out.println("Appointment not found.");
            return;
        }

        appointmentService.completeAppointment(appointmentId);

        System.out.println("Appointment completed successfully!");

        appointmentSubject.notifyObservers(
                appointment,
                "completed"
        );
    }

    /**
     * Generates and displays a bill for an existing appointment.
     */
    private static void generateBill() {

        System.out.println("\n========== GENERATE BILL ==========");

        System.out.print("Enter Appointment ID: ");
        int appointmentId = Integer.parseInt(scanner.nextLine());

        Appointment appointment =
                appointmentService.getAppointmentById(appointmentId);

        if (appointment == null) {
            System.out.println("Appointment not found.");
            return;
        }

        Bill bill = new Bill(appointment);

        bill.displayBill();
    }

    /**
     * Saves all doctor, patient, and appointment records to CSV files.
     */
    private static void saveAllData() {

        System.out.println("\n========== SAVING MEDITrack DATA ==========");

        System.out.println("Working Directory: "
                + System.getProperty("user.dir"));

        try {

            System.out.println("Saving doctors...");
            doctorService.saveDoctorsToCsv();

            System.out.println("Saving patients...");
            patientService.savePatientsToCsv();

            System.out.println("Saving appointments...");
            appointmentService.saveAppointmentsToCsv();

            System.out.println("\nAll data saved successfully!");

            System.out.println("Doctors saved: "
                    + doctorService.getAllDoctors().size());

            System.out.println("Patients saved: "
                    + patientService.getAllPatients().size());

            System.out.println("Appointments saved: "
                    + appointmentService.getAllAppointments().size());

            System.out.println(
                    "\nCheck the data folder inside the working directory."
            );

        } catch (Exception e) {

            System.out.println("\nError saving data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Recommends available doctors based on specialization and optional budget.
     */
    private static void recommendDoctors() {

        System.out.println("\n========== DOCTOR RECOMMENDATIONS ==========");

        var doctors = doctorService.getAllDoctors();

        if (doctors.isEmpty()) {
            System.out.println("No doctors are registered.");
            return;
        }

        System.out.println("\nAvailable Specializations:");

        for (Specialization specialization : Specialization.values()) {
            System.out.println("- " + specialization);
        }

        System.out.print("\nEnter required specialization: ");

        Specialization specialization =
                Specialization.valueOf(
                        scanner.nextLine().trim().toUpperCase()
                );

        System.out.print(
                "Enter maximum budget (press Enter for no budget limit): "
        );

        String budgetInput = scanner.nextLine().trim();

        BigDecimal maximumBudget = budgetInput.isEmpty()
                ? null
                : new BigDecimal(budgetInput);

        List<Doctor> recommendations =
                recommendationService.recommendDoctors(
                        doctors,
                        specialization,
                        maximumBudget
                );

        System.out.println("\n========== RECOMMENDED DOCTORS ==========");

        if (recommendations.isEmpty()) {
            System.out.println(
                    "No doctors match your specialization and budget."
            );
            return;
        }

        for (int i = 0; i < recommendations.size(); i++) {

            Doctor doctor = recommendations.get(i);

            System.out.println("\nRecommendation " + (i + 1));
            System.out.println("Doctor ID: " + doctor.getId());
            System.out.println("Name: " + doctor.getName());
            System.out.println(
                    "Specialization: " + doctor.getSpecialization()
            );
            System.out.println(
                    "Consultation Fee: Rs. " + doctor.getConsultationFee()
            );
            System.out.println("Available: " + doctor.isAvailable());
        }
    }

    /**
     * Suggests available appointment slots for a selected doctor.
     *
     * <p>Uses the doctor's existing bookings and the requested working
     * hours to identify available time slots.</p>
     */
    private static void suggestAppointmentSlots() {

        System.out.println("\n========== APPOINTMENT SLOT SUGGESTIONS ==========");

        System.out.print("Enter Doctor ID: ");
        int doctorId = Integer.parseInt(scanner.nextLine());

        Doctor doctor = doctorService.searchById(doctorId);

        if (doctor == null) {
            System.out.println("Doctor not found.");
            return;
        }

        if (!doctor.isAvailable()) {
            System.out.println("This doctor is currently unavailable.");
            return;
        }

        System.out.print("Enter appointment date (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        System.out.print("Enter working day start time (HH:mm): ");
        LocalTime startTime = LocalTime.parse(scanner.nextLine());

        System.out.print("Enter working day end time (HH:mm): ");
        LocalTime endTime = LocalTime.parse(scanner.nextLine());

        System.out.print("Enter appointment duration in minutes: ");
        int duration = Integer.parseInt(scanner.nextLine());

        List<LocalDateTime> suggestions =
                slotSuggestionService.suggestAvailableSlots(
                        doctor,
                        appointmentService.getAllAppointments(),
                        date,
                        startTime,
                        endTime,
                        duration
                );

        System.out.println("\n========== AVAILABLE SLOTS ==========");

        if (suggestions.isEmpty()) {
            System.out.println("No available slots found.");
            return;
        }

        for (LocalDateTime slot : suggestions) {
            System.out.println(
                    slot.format(DATE_FORMAT)
            );
        }

        System.out.println(
                "\nTotal available slots: " + suggestions.size()
        );
    }
}
