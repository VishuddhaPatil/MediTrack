
package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Appointment;

public class DoctorNotificationObserver implements AppointmentObserver {

    @Override
    public void update(Appointment appointment, String event) {
        System.out.println(
                "[DOCTOR NOTIFICATION] Dr. "
                        + appointment.getDoctor().getName()
                        + ", appointment ID "
                        + appointment.getId()
                        + " has been "
                        + event + "."
        );
    }
}
