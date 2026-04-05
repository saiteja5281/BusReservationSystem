package com.busbooking.model;

public class Booking {

    private int passengerId;
    private int busId;

    public Booking(int passengerId, int busId) {
        this.passengerId = passengerId;
        this.busId = busId;
    }

    public int getPassengerId() { return passengerId; }
    public int getBusId() { return busId; }
}