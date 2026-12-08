
package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Appointment;

public class CancelAppointmentWorkflow extends AppointmentWorkflow {

    @Override
    protected void performAction(Appointment appointment) {
        appointment.cancel();
        System.out.println("Appointment cancelled.");
    }
}
