package com.club.util;

public class CourtSlotAlreadyBookedException extends Exception {

    @Override
    public String toString() {
        return "Court slot already booked for this date and time";
    }
}
