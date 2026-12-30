package com.acme.shipment;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ShipmentRepository {
    private final JdbcTemplate jdbc;

    public ShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public long save(Shipment shipment) {
        return jdbc.execute((ConnectionCallback<Long>) connection -> {
            try (PreparedStatement insert = connection.prepareStatement(
                    "INSERT INTO shipment (destination, weight_kg) VALUES (?, ?)")) {
                insert.setString(1, shipment.getDestination());
                insert.setInt(2, shipment.getWeightKg());
                insert.executeUpdate();
            }
            try (Statement query = connection.createStatement();
                 ResultSet result = query.executeQuery("CALL SCOPE_IDENTITY()")) {
                if (!result.next()) {
                    throw new SQLException("No id generated");
                }
                return result.getLong(1);
            }
        });
    }

    public Shipment findById(long id) {
        return jdbc.queryForObject("SELECT destination, weight_kg FROM shipment WHERE id = ?",
                (rs, row) -> new Shipment(rs.getString("destination"), rs.getInt("weight_kg")), id);
    }
}
