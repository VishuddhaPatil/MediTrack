
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.util.SerializationUtil;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class EntitySerializationTest {

    public static void main(String[] args) {

        try {
            // 1. Create a doctor.
            Doctor doctor = new Doctor(
                    "Dr. Amit Sharma",
                    40,
                    "amit@test.com",
                    "9876543210",
                    Specialization.CARDIOLOGY,
                    new BigDecimal("800.00")
            );

            // 2. Create a patient.
            Patient patient = new Patient(
                    "Priya Patil",
                    28,
                    "priya@test.com",
                    "9876543211",
                    "O+",
                    "Regular checkup"
            );

            // 3. Create an appointment.
            Appointment appointment = new Appointment(
                    doctor,
                    patient,
                    LocalDateTime.now().plusDays(1),
                    "Heart checkup"
            );

            // 4. Save all three objects.
            SerializationUtil.saveObject(
                    "data/doctor-object.ser", doctor
            );

            SerializationUtil.saveObject(
                    "data/patient-object.ser", patient
            );

            SerializationUtil.saveObject(
                    "data/appointment-object.ser", appointment
            );

            System.out.println("All objects serialized successfully!");

            // 5. Restore the doctor.
            Doctor restoredDoctor = (Doctor)
                    SerializationUtil.loadObject(
                            "data/doctor-object.ser"
                    );

            // 6. Restore the patient.
            Patient restoredPatient = (Patient)
                    SerializationUtil.loadObject(
                            "data/patient-object.ser"
                    );

            // 7. Restore the appointment.
            Appointment restoredAppointment = (Appointment)
                    SerializationUtil.loadObject(
                            "data/appointment-object.ser"
                    );

            System.out.println("\n========== RESTORED DOCTOR ==========");
            restoredDoctor.displayDetails();

            System.out.println("\n========== RESTORED PATIENT ==========");
            restoredPatient.displayDetails();

            System.out.println("\n========== RESTORED APPOINTMENT ==========");
            restoredAppointment.displayAppointmentDetails();

            // 8. Verify restored objects.
            boolean doctorPassed =
                    doctor.getId() == restoredDoctor.getId()
                            && doctor.getName().equals(restoredDoctor.getName());

            boolean patientPassed =
                    patient.getId() == restoredPatient.getId()
                            && patient.getName().equals(restoredPatient.getName());

            boolean appointmentPassed =
                    appointment.getId() == restoredAppointment.getId()
                            && appointment.getPatient().getName().equals(
                            restoredAppointment.getPatient().getName()
                    )
                            && appointment.getDoctor().getName().equals(
                            restoredAppointment.getDoctor().getName()
                    );

            System.out.println("\n========== TEST RESULTS ==========");

            System.out.println("Doctor serialization: " +
                    (doctorPassed ? "PASSED" : "FAILED"));

            System.out.println("Patient serialization: " +
                    (patientPassed ? "PASSED" : "FAILED"));

            System.out.println("Appointment serialization: " +
                    (appointmentPassed ? "PASSED" : "FAILED"));

            if (doctorPassed && patientPassed && appointmentPassed) {
                System.out.println(
                        "\nALL SERIALIZATION TESTS PASSED!"
                );
            } else {
                System.out.println(
                        "\nSOME SERIALIZATION TESTS FAILED!"
                );
            }

        } catch (Exception e) {
            System.out.println(
                    "Serialization test error: " + e.getMessage()
            );
            e.printStackTrace();
        }
    }
}
