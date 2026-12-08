
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

    public class AppointmentTest {

        public static void main(String[] args) {

            System.out.println("===== MEDITrack APPOINTMENT TEST =====");

            Doctor doctor = new Doctor(
                    "Dr. Sharma",
                    42,
                    "sharma@meditrack.com",
                    "9876543210",
                    Specialization.CARDIOLOGY,
                    new BigDecimal("800.00")
            );

            Patient patient = new Patient(
                    "Rahul Patil",
                    28,
                    "rahul@gmail.com",
                    "9876543211",
                    "O+",
                    "Diabetes"
            );

            Appointment appointment = new Appointment(
                    doctor,
                    patient,
                    LocalDateTime.of(2026, 12, 10, 10, 30),
                    "Regular health checkup"
            );

            // Display initial appointment.
            appointment.displayAppointmentDetails();

            System.out.println();

            // Test rescheduling.
            appointment.reschedule(
                    LocalDateTime.of(2026, 12, 11, 11, 0)
            );

            System.out.println(
                    "New Date: " + appointment.getAppointmentDateTime()
            );

            System.out.println();

            // Test cancellation.
            appointment.cancel();

            System.out.println(
                    "Final Status: " + appointment.getStatus()
            );

            System.out.println(
                    "Entity Active: " + appointment.isActive()
            );

            System.out.println(
                    "Entity Type: " + appointment.getEntityType()
            );

            System.out.println("===== TEST COMPLETED =====");
        }
    }
