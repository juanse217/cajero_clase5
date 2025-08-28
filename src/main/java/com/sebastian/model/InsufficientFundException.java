package com.sebastian.model;

public class InsufficientFundException extends RuntimeException {
    public InsufficientFundException(String message){
        super(message);
    }
}
