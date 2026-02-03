package com.club.util;

public class ActiveDuesException extends Exception {

    @Override
    public String toString() {
        return "Member has active dues or pending bills";
    }
}
