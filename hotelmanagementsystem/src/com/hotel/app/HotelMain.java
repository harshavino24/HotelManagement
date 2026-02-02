package com.hotel.app;

import com.hotel.service.StayService;
import java.util.Date;

public class HotelMain {

    public static void main(String[] args) {

        StayService service = new StayService();

        try {
            service.checkInGuest("G1001", "R101", new Date(), 2500);
            System.out.println("Guest Checked-In");

            service.checkOutGuest(60001, new Date(), 300);
            System.out.println("Guest Checked-Out");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
