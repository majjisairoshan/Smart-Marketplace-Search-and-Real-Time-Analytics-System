package com.smartweb.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Daily sales / view event for range analytics.
 */
public class SaleEvent {
    private int dayIndex;       // 0-based day offset
    private long productId;
    private BigDecimal amount;
    private int quantity;
    private LocalDate date;

    public SaleEvent() {}

    public SaleEvent(int dayIndex, long productId, BigDecimal amount, int quantity, LocalDate date) {
        this.dayIndex = dayIndex;
        this.productId = productId;
        this.amount = amount;
        this.quantity = quantity;
        this.date = date;
    }

    public int getDayIndex() { return dayIndex; }
    public void setDayIndex(int dayIndex) { this.dayIndex = dayIndex; }
    public long getProductId() { return productId; }
    public void setProductId(long productId) { this.productId = productId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
