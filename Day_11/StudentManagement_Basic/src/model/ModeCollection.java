package model;

import java.math.BigDecimal;

public class ModeCollection {
    private final String paymentMode;
    private final BigDecimal totalCollection;

    public ModeCollection(String paymentMode, BigDecimal totalCollection) {
        this.paymentMode = paymentMode;
        this.totalCollection = totalCollection;
    }

    public String getPaymentMode() { return paymentMode; }
    public BigDecimal getTotalCollection() { return totalCollection; }
}
