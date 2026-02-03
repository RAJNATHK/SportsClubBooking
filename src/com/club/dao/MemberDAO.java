package com.club.dao;

import com.club.bean.Member;
import com.club.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    public Member findMember(String memberID) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement("SELECT * FROM MEMBER_TBL WHERE MEMBER_ID=?");
        ps.setString(1, memberID);

        ResultSet rs = ps.executeQuery();
        if (!rs.next())
            return null;

        Member m = new Member();
        m.setMemberID(rs.getString(1));
        m.setFullName(rs.getString(2));
        m.setMobile(rs.getString(3));
        m.setPrimarySport(rs.getString(4));
        m.setMembershipType(rs.getString(5));
        m.setOutstandingBalance(rs.getDouble(6));

        return m;
    }

    public List<Member> viewAllMembers() throws Exception {
        List<Member> list = new ArrayList<>();
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement("SELECT * FROM MEMBER_TBL");

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Member m = new Member();
            m.setMemberID(rs.getString(1));
            m.setFullName(rs.getString(2));
            m.setMobile(rs.getString(3));
            m.setPrimarySport(rs.getString(4));
            m.setMembershipType(rs.getString(5));
            m.setOutstandingBalance(rs.getDouble(6));
            list.add(m);
        }
        return list;
    }

    public boolean insertMember(Member member) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement("INSERT INTO MEMBER_TBL VALUES(?,?,?,?,?,?)");

        ps.setString(1, member.getMemberID());
        ps.setString(2, member.getFullName());
        ps.setString(3, member.getMobile());
        ps.setString(4, member.getPrimarySport());
        ps.setString(5, member.getMembershipType());
        ps.setDouble(6, 0);

        int rows = ps.executeUpdate();
        con.commit();
        return rows > 0;
    }

    public boolean updateOutstandingBalance(String memberID, double newBalance)
            throws Exception {

        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement(
                        "UPDATE MEMBER_TBL SET OUTSTANDING_BALANCE=? WHERE MEMBER_ID=?");

        ps.setDouble(1, newBalance);
        ps.setString(2, memberID);

        int rows = ps.executeUpdate();
        con.commit();
        return rows > 0;
    }

    public boolean deleteMember(String memberID) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps =
                con.prepareStatement("DELETE FROM MEMBER_TBL WHERE MEMBER_ID=?");
        ps.setString(1, memberID);

        int rows = ps.executeUpdate();
        con.commit();
        return rows > 0;
    }
}
