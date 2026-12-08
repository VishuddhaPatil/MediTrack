
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.strategy.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ObserverTest {

    public static void main(String[] args) {

        System.out.println("========== OBSERVER PATTERN TEST ==========");

        Doctor doctor = new Doctor(
                "Amit Sharma",
                40,
                "amit@example.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800")
        );

        Patient patient = new Patient(
                "Priya Patil",
                28,
                "priya@example.com",
                "9876543211",
                "O+",
                "Regular checkup"
        );

        Appointment appointment = new Appointment(
                doctor,
                patient,
                LocalDateTime.now().plusDays(1),
                "Heart checkup"
        );

        // Create the subject.
        AppointmentSubject subject = new AppointmentSubject();

        // Register observers.
        subject.addObserver(new PatientNotificationObserver());
        subject.addObserver(new DoctorNotificationObserver());

        // Complete the appointment.
        System.out.println("\n--- APPOINTMENT COMPLETED ---");

        appointment.complete();
        subject.notifyObservers(appointment, "completed");

        // Create another appointment for cancellation.
        Appointment appointment2 = new Appointment(
                doctor,
                patient,
                LocalDateTime.now().plusDays(2),
                "Follow-up checkup"
        );

        System.out.println("\n--- APPOINTMENT CANCELLED ---");

        appointment2.cancel();
        subject.notifyObservers(appointment2, "cancelled");

        System.out.println("\nObserver test PASSED!");
    }
}
