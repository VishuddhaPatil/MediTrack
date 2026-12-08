
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AppointmentPersistenceTest {

    public static void main(String[] args) throws IOException {

        // Create services
        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();
        AppointmentService appointmentService =
                new AppointmentService();

        // Create doctor
        Doctor doctor = new Doctor(
                "Dr. Amit Sharma",
                45,
                "amit@example.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("1000.00")
        );

        doctorService.addDoctor(doctor);

        // Create patient
        Patient patient = new Patient(
                "Priya Patil",
                28,
                "priya@example.com",
                "9876543211",
                "A+",
                "No known allergies"
        );

        patientService.addPatient(patient);

        // Save doctor and patient records first
        doctorService.saveDoctorsToCsv();
        patientService.savePatientsToCsv();

        // Create appointment
        LocalDateTime appointmentTime =
                LocalDateTime.now()
                        .plusDays(2)
                        .withHour(10)
                        .withMinute(0)
                        .withSecond(0)
                        .withNano(0);

        appointmentService.bookAppointment(
                doctor,
                patient,
                appointmentTime,
                "Regular heart checkup"
        );

        // Save appointment
        appointmentService.saveAppointmentsToCsv();

        // Create fresh services
        DoctorService newDoctorService = new DoctorService();
        PatientService newPatientService = new PatientService();
        AppointmentService newAppointmentService =
                new AppointmentService();

        // Load doctor and patient before appointment
        newDoctorService.loadDoctorsFromCsv();
        newPatientService.loadPatientsFromCsv();

        // Load appointment and restore relationships
        newAppointmentService.loadAppointmentsFromCsv(
                newDoctorService,
                newPatientService
        );

        // Verify restored appointment
        if (newAppointmentService.getAllAppointments().isEmpty()) {
            System.out.println("APPOINTMENT PERSISTENCE TEST FAILED");
            return;
        }

        Appointment loadedAppointment =
                newAppointmentService.getAllAppointments().get(0);

        boolean passed =
                loadedAppointment.getDoctor().getId() == doctor.getId()
                        && loadedAppointment.getPatient().getId() == patient.getId()
                        && loadedAppointment.getStatus().name().equals("BOOKED")
                        && loadedAppointment.getNotes()
                        .equals("Regular heart checkup");

        if (passed) {
            System.out.println(
                    "APPOINTMENT PERSISTENCE TEST PASSED"
            );

            loadedAppointment.displayAppointmentDetails();

        } else {
            System.out.println(
                    "APPOINTMENT PERSISTENCE TEST FAILED"
            );
        }
    }
}
