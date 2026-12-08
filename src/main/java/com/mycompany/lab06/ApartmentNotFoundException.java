package com.mycompany.lab06;

public class ApartmentNotFoundException extends Exception {
    public ApartmentNotFoundException(String message) { super(message); }
    public ApartmentNotFoundException(String message, Throwable cause) { super(message, cause); }
}
