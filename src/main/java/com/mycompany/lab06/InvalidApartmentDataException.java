package com.mycompany.lab06;

public class InvalidApartmentDataException extends RuntimeException {
    public InvalidApartmentDataException(String message) { super(message); }
    public InvalidApartmentDataException(String message, Throwable cause) { super(message, cause); }
}
