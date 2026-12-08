
package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;

public abstract class AppointmentWorkflow {

    // Template method: defines the fixed workflow.
    public final void processAppointment(Appointment appointment) {
        validateAppointment(appointment);
        performAction(appointment);
        displayResult(appointment);
    }

    // Common validation step.
    protected void validateAppointment(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException(
                    "Appointment cannot be null."
            );
        }

        if (appointment.getStatus() != AppointmentStatus.BOOKED) {
            throw new IllegalStateException(
                    "Only booked appointments can be processed."
            );
        }
    }

    // Child classes implement their own action.
    protected abstract void performAction(Appointment appointment);

    // Common result step.
    protected void displayResult(Appointment appointment) {
        System.out.println("Appointment ID: " + appointment.getId());
        System.out.println("Final Status: " + appointment.getStatus());
        System.out.println("Workflow completed successfully.");
    }
}
