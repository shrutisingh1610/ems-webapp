package com.deloitte.ems.exceptions;

public class EmsException extends Exception {
    public EmsException(String message) {
        super(message);
    }
    public EmsException(String message, Throwable cause) {
        super(message, cause);
    }
}