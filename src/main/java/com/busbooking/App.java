package com.busbooking;
import java.util.*;
import com.busbooking.dao.*;
import com.busbooking.model.*;
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BusDAO busDAO = new BusDAO();
        PassengerDAO passengerDAO = new PassengerDAO();
        BookingDAO bookingDAO = new BookingDAO();
        List<Bus> buses = busDAO.getAllBuses();
        System.out.println("\nAvailable Buses:");
        for (Bus bus : buses) {
            System.out.println(
                bus.getId() + " : " +
                bus.getBusName() + " | " +
                bus.getSource() + " -> " +
                bus.getDestination() +
                " | Seats: " + bus.getSeats()
            );
        }
        System.out.print("\nEnter Bus ID to book: ");
        int busId = sc.nextInt();
        sc.nextLine();
        int availableSeats = busDAO.getAvailableSeats(busId);
        if (availableSeats <= 0) {
            System.out.println("No seats available!");
            sc.close();
            return;
        }
        System.out.print("Passenger Name: ");
        String name = sc.nextLine();
        System.out.print("Passenger Age: ");
        int age = sc.nextInt();
        Passenger passenger = new Passenger(name, age);
        int passengerId = passengerDAO.addPassenger(passenger);
        if (passengerId == -1) {
            System.out.println("Passenger creation failed!");
            sc.close();
            return;
        }

        Booking booking = new Booking(passengerId, busId);
        boolean bookingDone = bookingDAO.bookSeat(booking);
        boolean seatReduced = busDAO.reduceSeat(busId);

        if (bookingDone && seatReduced) {
            System.out.println(" Booking Successful!");
            System.out.println("Remaining Seats: " + (availableSeats - 1));
        } else {
            System.out.println("Booking Failed!");
        }

        sc.close();
    }
}