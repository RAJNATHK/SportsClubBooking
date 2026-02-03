package com.club.dao;

import com.club.bean.CourtBooking;
import com.club.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourtBookingDAO {

    public int generateBookingID() throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement("SELECT NVL(MAX(BOOKING_ID),520000)+1 FROM COURT_BOOKING_TBL");

        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1);
    }

    public boolean recordBooking(CourtBooking booking) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement(
                        "INSERT INTO COURT_BOOKING_TBL VALUES(?,?,?,?,?,?,?,?)");

        ps.setInt(1, booking.getBookingID());
        ps.setString(2, booking.getMemberID());
        ps.setString(3, booking.getCourtCode());
        ps.setString(4, booking.getSport());
        ps.setDate(5, new java.sql.Date(booking.getBookingDate().getTime()));
        ps.setString(6, booking.getStartTime());
        ps.setString(7, booking.getEndTime());
        ps.setString(8, booking.getStatus());

        int rows = ps.executeUpdate();
        con.commit();
        return rows > 0;
    }

    public boolean updateBookingStatus(int bookingID, String status) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement(
                        "UPDATE COURT_BOOKING_TBL SET STATUS=? WHERE BOOKING_ID=?");

        ps.setString(1, status);
        ps.setInt(2, bookingID);

        int rows = ps.executeUpdate();
        con.commit();
        return rows > 0;
    }

    public List<CourtBooking> findBookingsByMember(String memberID) throws Exception {
        List<CourtBooking> list = new ArrayList<>();
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement(
                        "SELECT * FROM COURT_BOOKING_TBL WHERE MEMBER_ID=?");

        ps.setString(1, memberID);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            CourtBooking cb = new CourtBooking();
            cb.setBookingID(rs.getInt(1));
            cb.setMemberID(rs.getString(2));
            cb.setCourtCode(rs.getString(3));
            cb.setSport(rs.getString(4));
            cb.setBookingDate(rs.getDate(5));
            cb.setStartTime(rs.getString(6));
            cb.setEndTime(rs.getString(7));
            cb.setStatus(rs.getString(8));
            list.add(cb);
        }
        return list;
    }
}
