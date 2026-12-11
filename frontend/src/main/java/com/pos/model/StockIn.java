
package com.pos.model;

import java.time.LocalDateTime;

public class StockIn {
    private int stockInId;
    private int variantId;
    private int quantityAdded;
    private String note;
    private LocalDateTime receivedAt;

    public StockIn(int id, int variantId, int quantity,
                   String note, LocalDateTime receivedAt) {
        this.stockInId = id;
        this.variantId = variantId;
        this.quantityAdded = quantity;
        this.note = note;
        this.receivedAt = receivedAt;
    }

    public int getStockInId() { return stockInId; }
    public int getVariantId() { return variantId; }
    public int getQuantityAdded() { return quantityAdded; }
    public String getNote() { return note; }
    public LocalDateTime getReceivedAt() { return receivedAt; }
}

