package com.sebastian.app;

import com.sebastian.model.Account;
import com.sebastian.service.AccountDoesntExistException;
import com.sebastian.service.Atm;

public class AtmApp {
    public static void main(String[] args) {
        Atm atm = new Atm(); 

        atm.addAccount(new Account("1", 10000));
        try {
            atm.withdraw("1", 1000);
            atm.withdraw("0", 100);
            atm.withdraw("1", 10000);
        } catch (AccountDoesntExistException e) {
            e.printStackTrace();
        }
    }
}
