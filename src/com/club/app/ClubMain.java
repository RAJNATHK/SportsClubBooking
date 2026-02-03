package com.club.app;

import com.club.bean.Member;
import com.club.service.ClubService;

import java.util.Date;

public class ClubMain {

    public static void main(String[] args) {

        ClubService service = new ClubService();

        try {
            service.bookCourtSlot(
                    "MEMC1001",
                    "T-1",
                    "TENNIS",
                    new Date(),
                    "07:00",
                    "08:00"
            );

            service.cancelCourtBooking(520001);

            service.generateMonthlyBill("MEMC1002", "MAR-2026");

            System.out.println("Operations completed successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
