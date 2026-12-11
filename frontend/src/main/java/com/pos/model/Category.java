
package com.pos.model;

public class Category {
    private int categoryId;
    private String categoryName;
    private String description;

    public Category(int id, String name, String description) {
        this.categoryId = id;
        this.categoryName = name;
        this.description = description;
    }

    public int getCategoryId() { return categoryId; }
    public String getCategoryName() { return categoryName; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return categoryName;
    }
}

