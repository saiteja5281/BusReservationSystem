package com.busbooking.dao;

import java.sql.*;

import com.busbooking.config.DBConnection;
import com.busbooking.model.Booking;

public class BookingDAO {

    public boolean bookSeat(Booking booking) {

        String query =
            "INSERT INTO bookings(passenger_id, bus_id) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, booking.getPassengerId());
            ps.setInt(2, booking.getBusId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}