package com.atm.model;

public class Customer {

    public final String ACNumber;
    public final String name;

    public final String card;
    public final String pin;
    public int failAttempt;

    public double BALANCE;
    
    public Customer(String ACNumber, String name, String card, String pin, double BALANCE) {
        this.ACNumber = ACNumber;
        this.name = name;
        this.card = card;
        this.pin = pin;
        this.failAttempt = 3;
        this.BALANCE = BALANCE;
    }

    public String getAccountNumber(){
        return this.ACNumber;
    }

    public String getCard(){
        return this.card;
    }

    public String getPin(){
        return this.pin;
    }

    public double getBalance(){
        return this.BALANCE;
    }

    public int getFailAttempt(){
        return this.failAttempt;
    }

    public boolean deposit(double cash){
        if(cash <= 0) return false;
        this.BALANCE += cash;
        return true;
    }

    public boolean withdraw(double cash){
        if(cash <= 0 || cash > this.BALANCE) return false;
        this.BALANCE -= cash;
        return true;
    }

    public void decreaseAttempt(){
        this.failAttempt--;
    }

}
