package com.club.dao;

import com.club.bean.Bill;
import com.club.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillDAO {

    public int generateBillID() throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement("SELECT NVL(MAX(BILL_ID),630000)+1 FROM BILL_TBL");

        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1);
    }

    public boolean recordBill(Bill bill) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement(
                        "INSERT INTO BILL_TBL VALUES(?,?,?,?,?,?,?,?)");

        ps.setInt(1, bill.getBillID());
        ps.setString(2, bill.getMemberID());
        ps.setString(3, bill.getBillingMonth());
        ps.setInt(4, bill.getTotalSessions());
        ps.setDouble(5, bill.getSubscriptionAmount());
        ps.setDouble(6, bill.getUsageCharges());
        ps.setDouble(7, bill.getTotalAmount());
        ps.setString(8, bill.getStatus());

        int rows = ps.executeUpdate();
        con.commit();
        return rows > 0;
    }

    public List<Bill> findPendingBillsByMember(String memberID) throws Exception {
        List<Bill> list = new ArrayList<>();
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement(
                        "SELECT * FROM BILL_TBL WHERE MEMBER_ID=? AND STATUS='PENDING'");

        ps.setString(1, memberID);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Bill b = new Bill();
            b.setBillID(rs.getInt(1));
            b.setMemberID(rs.getString(2));
            b.setBillingMonth(rs.getString(3));
            b.setTotalSessions(rs.getInt(4));
            b.setSubscriptionAmount(rs.getDouble(5));
            b.setUsageCharges(rs.getDouble(6));
            b.setTotalAmount(rs.getDouble(7));
            b.setStatus(rs.getString(8));
            list.add(b);
        }
        return list;
    }
}
