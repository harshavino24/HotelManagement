package com.hotel.dao;

import com.hotel.bean.Stay;
import com.hotel.util.DBUtil;

import java.sql.*;

public class StayDAO {

	public int generateStayID(Connection con) throws Exception {
	    Statement st = con.createStatement();
	    ResultSet rs =
	        st.executeQuery("SELECT NVL(MAX(STAY_ID),60000)+1 FROM STAY_TBL");
	    rs.next();
	    return rs.getInt(1);
	}

	public boolean recordCheckIn(Connection con, Stay stay) throws Exception {
	    PreparedStatement ps =
	        con.prepareStatement("INSERT INTO STAY_TBL VALUES (?,?,?,?,?,?,?,?)");

	    ps.setInt(1, stay.getStayID());
	    ps.setString(2, stay.getGuestID());
	    ps.setString(3, stay.getRoomNumber());
	    ps.setDate(4, new java.sql.Date(stay.getCheckInDate().getTime()));
	    ps.setDate(5, null);
	    ps.setDouble(6, stay.getRoomRate());
	    ps.setDouble(7, 0);
	    ps.setString(8, "ACTIVE");

	    ps.executeUpdate();
	    return true;
	}

    

    public boolean closeStay(int stayID, double extras, java.util.Date checkOut) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
            con.prepareStatement(
              "UPDATE STAY_TBL SET CHECK_OUT_DATE=?, EXTRAS=?, STATUS='CLOSED' WHERE STAY_ID=?"
            );

        ps.setDate(1, new java.sql.Date(checkOut.getTime()));
        ps.setDouble(2, extras);
        ps.setInt(3, stayID);
        ps.executeUpdate();
        return true;
    }
}
