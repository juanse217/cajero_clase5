package com.sebastian.model;

public class Account {
    private String accountNumber;
    private double funds;
    
    public Account(String accountNumber, double funds){
        this.accountNumber = accountNumber;
        this.funds = funds; 
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getFunds() {
        return funds;
    }

    public void withdraw(double amount){
        if(amount > funds){
            throw new InsufficientFundException("Not enough funds to withdraw money");
        }else{
            funds -= amount; 
            System.out.println("Succesful withdraw");
        }
    }
}
