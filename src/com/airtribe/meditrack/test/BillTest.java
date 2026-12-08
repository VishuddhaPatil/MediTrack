
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.interfaces.Payable;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BillTest {

    public static void main(String[] args) {

        System.out.println("===== MEDITrack BILL TEST =====");

        Doctor doctor = new Doctor(
                "Dr. Sharma",
                42,
                "sharma@meditrack.com",
                "9876543210",
                Specialization.CARDIOLOGY,
                new BigDecimal("800.00")
        );

        Patient patient = new Patient(
                "Rahul Patil",
                28,
                "rahul@gmail.com",
                "9876543211",
                "O+",
                "Diabetes"
        );

        Appointment appointment = new Appointment(
                doctor,
                patient,
                LocalDateTime.of(2026, 12, 10, 10, 30),
                "Regular health checkup"
        );

        Bill bill = new Bill(appointment);

        // Demonstrate interface-based polymorphism.
        Payable payable = bill;

        System.out.println("Subtotal: Rs. " + payable.getSubtotal());
        System.out.println("Tax: Rs. " + payable.calculateTax());
        System.out.println("Total: Rs. " + payable.calculateTotal());

        System.out.println();

        // Display complete bill.
        bill.displayBill();

        System.out.println();

        // Generate immutable summary.
        BillSummary summary = bill.generateBillSummary();

        System.out.println("===== IMMUTABLE BILL SUMMARY =====");
        System.out.println(summary);

        // Verify calculated values.
        boolean subtotalCorrect =
                payable.getSubtotal().compareTo(
                        new BigDecimal("800.00")
                ) == 0;

        boolean taxCorrect =
                payable.calculateTax().compareTo(
                        new BigDecimal("144.00")
                ) == 0;

        boolean totalCorrect =
                payable.calculateTotal().compareTo(
                        new BigDecimal("944.00")
                ) == 0;

        System.out.println("Subtotal Test: " + subtotalCorrect);
        System.out.println("Tax Test: " + taxCorrect);
        System.out.println("Total Test: " + totalCorrect);

        System.out.println("===== TEST COMPLETED =====");
    }
}
