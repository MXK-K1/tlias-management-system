package com.tlias.exception;

public class DeptHasEmployeesException extends RuntimeException{
    public DeptHasEmployeesException(String message) {
        super(message);
    }
}
