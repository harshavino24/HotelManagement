package com.hotel.util;

public class ActiveStayException extends Exception {
    public String toString() {
        return "Guest has active stay. Cannot delete.";
    }
}
