package com.hotel.service;

import com.hotel.bean.*;
import com.hotel.dao.*;
import com.hotel.util.*;

import java.sql.Connection;
import java.util.Date;

public class StayService {

    GuestDAO guestDAO = new GuestDAO();
    StayDAO stayDAO = new StayDAO();

    public boolean checkInGuest(String guestID, String room, Date date, double rate)
            throws Exception {

        if (guestID == null || room == null || rate <= 0)
            throw new ValidationException();

        Connection con = DBUtil.getDBConnection();

        try {
            Guest g = guestDAO.findGuest(con, guestID);
            if (g == null) return false;

            int stayID = stayDAO.generateStayID(con);

            Stay s = new Stay();
            s.setStayID(stayID);
            s.setGuestID(guestID);
            s.setRoomNumber(room);
            s.setCheckInDate(date);
            s.setRoomRate(rate);
            s.setStatus("ACTIVE");

            stayDAO.recordCheckIn(con, s);

            // ✅ COMMIT once
            con.commit();
            return true;

        } catch (Exception e) {
            // ✅ ROLLBACK works now
            con.rollback();
            throw e;
        } finally {
            con.close();
        }
    }


    public boolean checkOutGuest(int stayID, Date date, double extras)
            throws Exception {

        if (stayID <= 0)
            throw new ValidationException();

        Connection con = DBUtil.getDBConnection();
        try {
            stayDAO.closeStay(stayID, extras, date);
            con.commit();
            return true;
        } catch (Exception e) {
            con.rollback();
            throw e;
        }
    }
}
