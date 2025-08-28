package com.sebastian.service;

import java.util.HashMap;

import com.sebastian.model.Account;

public class Atm {
    private HashMap<String, Account> accounts = new HashMap<>();

    public void addAccount(Account account){
        accounts.put(account.getAccountNumber(), account);
    }

    public void withdraw(String accountNumber, double amount) throws AccountDoesntExistException{
        Account acc = accounts.get(accountNumber); 

        if(acc == null){
            throw new AccountDoesntExistException("The account doesn't exist");
        }else{
            acc.withdraw(amount);
        }
    }
    
}
