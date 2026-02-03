package com.club.service;

import com.club.bean.*;
import com.club.dao.*;
import com.club.util.*;

import java.util.Date;
import java.util.List;

public class ClubService {

    MemberDAO memberDAO = new MemberDAO();
    CourtBookingDAO bookingDAO = new CourtBookingDAO();
    BillDAO billDAO = new BillDAO();

    public Member viewMemberDetails(String memberID) throws Exception {
        if (memberID == null || memberID.trim().isEmpty())
            throw new ValidationException();

        return memberDAO.findMember(memberID);
    }

    public boolean addNewMember(Member member) throws Exception {
        if (member.getMemberID() == null || member.getFullName() == null)
            throw new ValidationException();

        if (memberDAO.findMember(member.getMemberID()) != null)
            return false;

        member.setOutstandingBalance(0);
        return memberDAO.insertMember(member);
    }

    public boolean removeMember(String memberID) throws Exception {
        List<Bill> bills = billDAO.findPendingBillsByMember(memberID);
        if (!bills.isEmpty())
            throw new ActiveDuesException();

        return memberDAO.deleteMember(memberID);
    }

    public boolean bookCourtSlot(String memberID, String courtCode, String sport,
                                 Date bookingDate, String startTime, String endTime)
            throws Exception {

        if (memberID == null || courtCode == null)
            throw new ValidationException();

        if (memberDAO.findMember(memberID) == null)
            return false;

        CourtBooking booking = new CourtBooking();
        booking.setBookingID(bookingDAO.generateBookingID());
        booking.setMemberID(memberID);
        booking.setCourtCode(courtCode);
        booking.setSport(sport);
        booking.setBookingDate(bookingDate);
        booking.setStartTime(startTime);
        booking.setEndTime(endTime);
        booking.setStatus("BOOKED");

        return bookingDAO.recordBooking(booking);
    }

    public boolean cancelCourtBooking(int bookingID) throws Exception {
        if (bookingID <= 0)
            throw new ValidationException();

        return bookingDAO.updateBookingStatus(bookingID, "CANCELLED");
    }

    public boolean generateMonthlyBill(String memberID, String billingMonth)
            throws Exception {

        Member member = memberDAO.findMember(memberID);
        if (member == null)
            return false;

        double subscription;
        if (member.getMembershipType().equals("BASIC"))
            subscription = 1000;
        else if (member.getMembershipType().equals("STANDARD"))
            subscription = 1500;
        else
            subscription = 2000;

        double usageCharges = 400;
        double total = subscription + usageCharges;

        Bill bill = new Bill();
        bill.setBillID(billDAO.generateBillID());
        bill.setMemberID(memberID);
        bill.setBillingMonth(billingMonth);
        bill.setTotalSessions(4);
        bill.setSubscriptionAmount(subscription);
        bill.setUsageCharges(usageCharges);
        bill.setTotalAmount(total);
        bill.setStatus("PENDING");

        billDAO.recordBill(bill);
        memberDAO.updateOutstandingBalance(
                memberID,
                member.getOutstandingBalance() + total
        );
        return true;
    }
}
