
package com.pos.model;

public class Inventory {
    private int variantId;
    private int quantity;
    private int lowStockLevel;

    public Inventory(int variantId, int quantity, int lowStockLevel) {
        this.variantId = variantId;
        this.quantity = quantity;
        this.lowStockLevel = lowStockLevel;
    }

    public int getVariantId() {
        return variantId;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getLowStockLevel() {
        return lowStockLevel;
    }

    public boolean isLowStock() {
        return quantity <= lowStockLevel;
    }
}

