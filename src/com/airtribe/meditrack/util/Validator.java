package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

public final class Validator {

    private Validator() {}

    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidDataException("Name cannot be empty.");
        }
    }

    public static void validateAge(int age) {
        if (age <= 0 || age > 120) {
            throw new InvalidDataException(
                    "Age must be between 1 and 120."
            );
        }
    }

    public static void validateEmail(String email) {
        if (email == null ||
                !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new InvalidDataException("Invalid email address.");
        }
    }

    public static void validatePhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new InvalidDataException(
                    "Phone number must contain exactly 10 digits."
            );
        }
    }

    public static void validatePositiveAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new InvalidDataException(
                    "Amount must be greater than zero."
            );
        }
    }
}