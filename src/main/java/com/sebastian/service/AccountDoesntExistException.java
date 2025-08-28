package com.sebastian.service;

public class AccountDoesntExistException extends Exception {
    public AccountDoesntExistException(String message){
        super(message);
    }
}
