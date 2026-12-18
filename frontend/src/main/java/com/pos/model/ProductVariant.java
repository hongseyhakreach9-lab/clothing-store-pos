
package com.pos.model;

import java.math.BigDecimal;

public class ProductVariant {
    private int variantId;
    private int productId;
    private String size;
    private String color;
    private BigDecimal price;

    public ProductVariant(int variantId, int productId,
                          String size, String color, BigDecimal price) {
        this.variantId = variantId;
        this.productId = productId;
        this.size = size;
        this.color = color;
        this.price = price;
    }

    public int getVariantId() {
        return variantId;
    }

    public int getProductId() {
        return productId;
    }

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
