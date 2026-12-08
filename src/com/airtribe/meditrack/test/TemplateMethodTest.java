
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.strategy.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TemplateMethodTest {

    public static void main(String[] args) {

        System.out.println("========== TEMPLATE METHOD PATTERN TEST ==========");

        Doctor doctor = new Doctor(
                "Dr. Amit Sharma",
                40,
                "amit@example.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800")
        );

        Patient patient1 = new Patient(
                "Priya Patil",
                28,
                "priya@example.com",
                "9876543211",
                "O+",
                "Regular checkup"
        );

        Patient patient2 = new Patient(
                "Rahul Patil",
                30,
                "rahul@example.com",
                "9876543212",
                "A+",
                "Heart checkup"
        );

        Appointment appointment1 = new Appointment(
                doctor,
                patient1,
                LocalDateTime.now().plusDays(1),
                "Regular consultation"
        );

        Appointment appointment2 = new Appointment(
                doctor,
                patient2,
                LocalDateTime.now().plusDays(2),
                "Follow-up consultation"
        );

        // Complete appointment workflow
        System.out.println("\n--- COMPLETION WORKFLOW ---");

        AppointmentWorkflow completionWorkflow =
                new CompleteAppointmentWorkflow();

        completionWorkflow.processAppointment(appointment1);

        // Cancel appointment workflow
        System.out.println("\n--- CANCELLATION WORKFLOW ---");

        AppointmentWorkflow cancellationWorkflow =
                new CancelAppointmentWorkflow();

        cancellationWorkflow.processAppointment(appointment2);

        // Verify results
        System.out.println("\n--- FINAL VERIFICATION ---");

        System.out.println(
                "Appointment 1: " + appointment1.getStatus()
        );

        System.out.println(
                "Appointment 2: " + appointment2.getStatus()
        );

        if (appointment1.getStatus() == AppointmentStatus.COMPLETED
                && appointment2.getStatus() == AppointmentStatus.CANCELLED) {

            System.out.println("\nTemplate Method test PASSED!");

        } else {
            System.out.println("\nTemplate Method test FAILED!");
        }
    }
}
