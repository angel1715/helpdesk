package com.angel.helpdesk.common;

public class ConflictException extends RuntimeException {   // "No se permite ahora"
    public ConflictException(String message) { super(message); }
}