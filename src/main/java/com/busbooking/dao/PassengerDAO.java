package com.busbooking.dao;

import java.sql.*;

import com.busbooking.config.DBConnection;
import com.busbooking.model.Passenger;

public class PassengerDAO {

    public int addPassenger(Passenger passenger) {

        String query =
            "INSERT INTO passengers(name, age) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(query,
                 Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, passenger.getName());
            ps.setInt(2, passenger.getAge());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); 
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
}