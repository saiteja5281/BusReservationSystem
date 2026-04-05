package com.busbooking.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.busbooking.config.DBConnection;
import com.busbooking.model.Bus;
public class BusDAO {
    public List<Bus> getAllBuses() {
        List<Bus> buses = new ArrayList<>();
        String sql = "SELECT id, bus_name, source, destination, seats FROM buses";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                buses.add(mapRowToBus(rs));
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return buses;
    }
    public int getAvailableSeats(int busId) {
        String sql = "SELECT seats FROM buses WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, busId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("seats");
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return 0;
    }
    public boolean reduceSeat(int busId) {
        String sql = "UPDATE buses SET seats = seats - 1 WHERE id = ? AND seats > 0";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, busId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            return false;
        }
    }

    public Bus mapRowToBus(ResultSet rs) throws SQLException {
        return new Bus(
            rs.getInt("id"),
            rs.getString("bus_name"),
            rs.getString("source"),
            rs.getString("destination"),
            rs.getInt("seats")
        );
    }
}