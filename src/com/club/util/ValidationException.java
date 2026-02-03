package com.club.util;

public class ValidationException extends Exception {

    @Override
    public String toString() {
        return "Validation failed: Invalid input data";
    }
}
