
package com.airtribe.meditrack.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public final class BillSummary {

    private final int billId;
    private final String patientName;
    private final String doctorName;
    private final BigDecimal subtotal;
    private final BigDecimal tax;
    private final BigDecimal total;
    private final LocalDateTime generatedAt;

    public BillSummary(
            int billId,
            String patientName,
            String doctorName,
            BigDecimal subtotal,
            BigDecimal tax,
            BigDecimal total,
            LocalDateTime generatedAt
    ) {
        this.billId = billId;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.subtotal = subtotal;
        this.tax = tax;
        this.total = total;
        this.generatedAt = generatedAt;
    }

    public int getBillId() {
        return billId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getTax() {
        return tax;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    @Override
    public String toString() {
        return "BillSummary{" +
                "billId=" + billId +
                ", patientName='" + patientName + '\'' +
                ", doctorName='" + doctorName + '\'' +
                ", subtotal=" + subtotal +
                ", tax=" + tax +
                ", total=" + total +
                ", generatedAt=" + generatedAt +
                '}';
    }
}
