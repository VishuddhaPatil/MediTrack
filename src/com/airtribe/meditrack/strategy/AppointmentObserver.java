
package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Appointment;

public interface AppointmentObserver {

    void update(Appointment appointment, String event);
}
