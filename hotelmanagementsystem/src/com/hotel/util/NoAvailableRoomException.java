package com.hotel.util;

public class NoAvailableRoomException extends Exception {
    public String toString() {
        return "Room not available or already occupied";
    }
}
