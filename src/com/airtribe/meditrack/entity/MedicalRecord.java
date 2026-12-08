
package com.airtribe.meditrack.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.io.Serializable;

public class MedicalRecord implements Serializable {

    private final List<String> conditions;

    public MedicalRecord() {
        this.conditions = new ArrayList<>();
    }

    public MedicalRecord(String initialHistory) {
        this();

        if (initialHistory != null &&
                !initialHistory.trim().isEmpty()) {
            conditions.add(initialHistory.trim());
        }
    }

    // Copy constructor.
    public MedicalRecord(MedicalRecord original) {
        this();

        if (original != null) {
            this.conditions.addAll(original.conditions);
        }
    }

    public void addCondition(String condition) {
        if (condition == null || condition.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Medical condition cannot be empty."
            );
        }

        conditions.add(condition.trim());
    }

    public void removeCondition(String condition) {
        conditions.remove(condition);
    }

    public void clearConditions() {
        conditions.clear();
    }

    public List<String> getConditions() {
        return Collections.unmodifiableList(conditions);
    }

    @Override
    public String toString() {
        if (conditions.isEmpty()) {
            return "No known medical history";
        }

        return String.join(", ", conditions);
    }
}
