
package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Appointment;

public class PatientNotificationObserver implements AppointmentObserver {

    @Override
    public void update(Appointment appointment, String event) {
        System.out.println(
                "[PATIENT NOTIFICATION] Hello "
                        + appointment.getPatient().getName()
                        + ", your appointment ID "
                        + appointment.getId()
                        + " has been "
                        + event + "."
        );
    }
}
