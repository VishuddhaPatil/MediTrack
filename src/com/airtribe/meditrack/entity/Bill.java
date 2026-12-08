
package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.interfaces.Payable;
import com.airtribe.meditrack.util.IdGenerator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

public class Bill extends MedicalEntity implements Payable {

    private final Appointment appointment;
    private final BigDecimal subtotal;
    private final BigDecimal tax;
    private final BigDecimal total;
    private final LocalDateTime generatedAt;

    public Bill(Appointment appointment) {
        super(IdGenerator.generateId());

        if (appointment == null) {
            throw new InvalidDataException(
                    "Appointment is required to generate a bill."
            );
        }

        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new InvalidDataException(
                    "Cannot generate a bill for a cancelled appointment."
            );
        }

        this.appointment = appointment;
        this.subtotal = appointment.getDoctor()
                .getConsultationFee()
                .setScale(2, RoundingMode.HALF_UP);

        this.tax = calculateTaxAmount(subtotal);
        this.total = subtotal.add(tax).setScale(2, RoundingMode.HALF_UP);
        this.generatedAt = LocalDateTime.now();
    }

    private BigDecimal calculateTaxAmount(BigDecimal amount) {
        return amount
                .multiply(BigDecimal.valueOf(Constants.TAX_RATE))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    @Override
    public BigDecimal getSubtotal() {
        return subtotal;
    }

    @Override
    public BigDecimal calculateTax() {
        return tax;
    }

    @Override
    public BigDecimal calculateTotal() {
        return total;
    }

    @Override
    public String getEntityType() {
        return "BILL";
    }

    public BillSummary generateBillSummary() {
        return new BillSummary(
                getId(),
                appointment.getPatient().getName(),
                appointment.getDoctor().getName(),
                subtotal,
                tax,
                total,
                generatedAt
        );
    }

    public void displayBill() {
        System.out.println("========== MEDITrack BILL ==========");
        System.out.println("Bill ID: " + getId());
        System.out.println(
                "Patient: " + appointment.getPatient().getName()
        );
        System.out.println(
                "Doctor: " + appointment.getDoctor().getName()
        );
        System.out.println("Subtotal: Rs. " + subtotal);
        System.out.println("Tax (18%): Rs. " + tax);
        System.out.println("Total: Rs. " + total);
        System.out.println("Generated At: " + generatedAt);
        System.out.println("====================================");
    }
    @Override
    public void generateBill() {
        displayBill();
    }
}

