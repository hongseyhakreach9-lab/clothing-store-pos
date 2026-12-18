
package com.pos.dao;

import com.pos.config.DatabaseConnection;

import java.sql.*;

public class StockInDAO {

    public void receiveStock(int variantId, int quantity, String note)
            throws SQLException {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be greater than zero."
            );
        }

        String updateSQL = """
            UPDATE inventory
            SET quantity = quantity + ?
            WHERE variant_id = ?
            """;

        String insertSQL = """
            INSERT INTO stock_in
            (variant_id, quantity_added, note)
            VALUES (?, ?, ?)
            """;

        try (Connection con = DatabaseConnection.getConnection()) {
            con.setAutoCommit(false);

            try {
                try (PreparedStatement ps = con.prepareStatement(updateSQL)) {
                    ps.setInt(1, quantity);
                    ps.setInt(2, variantId);

                    if (ps.executeUpdate() == 0) {
                        throw new SQLException("Inventory variant not found.");
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(insertSQL)) {
                    ps.setInt(1, variantId);
                    ps.setInt(2, quantity);
                    ps.setString(3, note);
                    ps.executeUpdate();
                }

                con.commit();

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }
}

