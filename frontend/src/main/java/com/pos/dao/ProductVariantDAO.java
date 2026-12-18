
package com.pos.dao;

import com.pos.config.DatabaseConnection;
import com.pos.model.ProductVariant;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductVariantDAO {

    public boolean addVariant(ProductVariant variant) throws SQLException {
        String sql = """
            INSERT INTO product_variants
            (product_id, size, color, price)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, variant.getProductId());
            ps.setString(2, variant.getSize());
            ps.setString(3, variant.getColor());
            ps.setBigDecimal(4, variant.getPrice());

            return ps.executeUpdate() > 0;
        }
    }

    public List<ProductVariant> getVariantsByProduct(int productId)
            throws SQLException {

        List<ProductVariant> variants = new ArrayList<>();

        String sql = """
            SELECT * FROM product_variants
            WHERE product_id=?
            """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    variants.add(new ProductVariant(
                        rs.getInt("variant_id"),
                        rs.getInt("product_id"),
                        rs.getString("size"),
                        rs.getString("color"),
                        rs.getBigDecimal("price")
                    ));
                }
            }
        }

        return variants;
    }
}

