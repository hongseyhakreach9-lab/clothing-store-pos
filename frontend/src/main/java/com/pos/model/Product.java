
package com.pos.model;

public class Product {
    private int productId;
    private String productName;
    private int categoryId;
    private String description;
    private String imagePath;

    public Product(int id, String name, int categoryId,
                   String description, String imagePath) {
        this.productId = id;
        this.productName = name;
        this.categoryId = categoryId;
        this.description = description;
        this.imagePath = imagePath;
    }

    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public int getCategoryId() { return categoryId; }
    public String getDescription() { return description; }
    public String getImagePath() { return imagePath; }

    public void setProductName(String name) { this.productName = name; }
    public void setCategoryId(int id) { this.categoryId = id; }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
}


