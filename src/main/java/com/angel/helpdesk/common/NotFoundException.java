package com.angel.helpdesk.common;

public class NotFoundException extends RuntimeException {   // "No existe"
    public NotFoundException(String message) { super(message); }
}