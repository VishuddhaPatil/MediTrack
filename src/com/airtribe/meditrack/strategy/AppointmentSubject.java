
package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Appointment;
import java.util.ArrayList;
import java.util.List;

public class AppointmentSubject {

    private final List<AppointmentObserver> observers =
            new ArrayList<>();

    public void addObserver(AppointmentObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException(
                    "Observer cannot be null."
            );
        }

        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(AppointmentObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(Appointment appointment, String event) {
        for (AppointmentObserver observer : observers) {
            observer.update(appointment, event);
        }
    }
}
