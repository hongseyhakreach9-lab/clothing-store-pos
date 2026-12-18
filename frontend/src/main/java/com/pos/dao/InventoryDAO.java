
package com.pos.dao;

import com.pos.config.DatabaseConnection;
import com.pos.model.Inventory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InventoryDAO {

    public List<Inventory> getLowStockProducts() throws SQLException {
        List<Inventory> inventoryList = new ArrayList<>();

        String sql = """
            SELECT variant_id, quantity, low_stock_level
            FROM inventory
            WHERE quantity <= low_stock_level
            """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                inventoryList.add(new Inventory(
                    rs.getInt("variant_id"),
                    rs.getInt("quantity"),
                    rs.getInt("low_stock_level")
                ));
            }
        }

        return inventoryList;
    }
}

