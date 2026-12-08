
package com.airtribe.meditrack.interfaces;

import java.math.BigDecimal;

public interface Payable {

    BigDecimal getSubtotal();

    BigDecimal calculateTax();

    BigDecimal calculateTotal();

    void generateBill();
}
