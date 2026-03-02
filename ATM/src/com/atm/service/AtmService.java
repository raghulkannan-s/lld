package com.atm.service;

import com.atm.model.Customer;

public class AtmService {

    private final String card;
    private final String pin;

    private final static BankService bank = new BankService();

    static {
        Customer c1 = new Customer("1", "Kannan", "20", "1234", 1000.0);
        bank.addCustomer(c1);
    }

    public AtmService(String card, String pin) {
        this.card = card;
        this.pin = pin;
    }

    public void checkBalance() {
        bank.checkBalance(this.card);
    }

    public void deposit(double cash) {
        bank.deposit(this.card, cash);
    }

    public void withdraw(double cash) {
        bank.withdraw(this.card, cash);
    }

    public boolean verify() {
        return bank.verify(this.card, this.pin);
    }
}
