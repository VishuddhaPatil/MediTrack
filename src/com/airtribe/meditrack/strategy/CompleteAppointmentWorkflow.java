
package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Appointment;

public class CompleteAppointmentWorkflow extends AppointmentWorkflow {

    @Override
    protected void performAction(Appointment appointment) {
        appointment.complete();
        System.out.println("Appointment completed.");
    }
}
