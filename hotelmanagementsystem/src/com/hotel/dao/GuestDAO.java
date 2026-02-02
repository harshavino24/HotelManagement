package com.hotel.dao;

import com.hotel.bean.Guest;
import com.hotel.util.DBUtil;

import java.sql.*;
import java.util.*;

public class GuestDAO {

	public Guest findGuest(Connection con, String guestID) throws Exception {

	    PreparedStatement ps =
	        con.prepareStatement(
	            "SELECT * FROM GUEST_TBL WHERE GUEST_ID=?"
	        );

	    ps.setString(1, guestID);
	    ResultSet rs = ps.executeQuery();

	    if (rs.next()) {
	        Guest g = new Guest();
	        g.setGuestID(rs.getString(1));
	        g.setFullName(rs.getString(2));
	        g.setPhone(rs.getString(3));
	        g.setEmail(rs.getString(4));
	        g.setPaymentPreference(rs.getString(5));
	        return g;
	    }
	    return null;
	}



    public boolean insertGuest(Guest g) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement("INSERT INTO GUEST_TBL VALUES (?,?,?,?,?)");

        ps.setString(1, g.getGuestID());
        ps.setString(2, g.getFullName());
        ps.setString(3, g.getPhone());
        ps.setString(4, g.getEmail());
        ps.setString(5, g.getPaymentPreference());

        ps.executeUpdate();
        con.commit();
        return true;
    }

    public boolean deleteGuest(String guestID) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement("DELETE FROM GUEST_TBL WHERE GUEST_ID=?");
        ps.setString(1, guestID);
        ps.executeUpdate();
        con.commit();
        return true;
    }
}
