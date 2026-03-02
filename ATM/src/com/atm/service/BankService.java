package com.atm.service;

import com.atm.model.Customer;
import com.atm.repository.CustomerRepository;

public class BankService {
    
    CustomerRepository repo = new CustomerRepository();
    public void decreaseAttempt(String card){
        Customer c = repo.getCustomerWithCard(card);
        if (c == null) return;
        new CustomerService(c).decreaseAttempt();
    }

    public boolean deposit(String card, double cash){
        Customer c = repo.getCustomerWithCard(card);
        if (c == null) return false;
        return new CustomerService(c).deposit(cash);
    }

    public boolean withdraw(String card, double cash){
        Customer c = repo.getCustomerWithCard(card);
        if (c == null) return false;
        return new CustomerService(c).withdraw(cash);
    }

    public void checkBalance(String card){
        Customer c = repo.getCustomerWithCard(card);
        if (c == null) { System.out.println("Card not found."); return; }
        new CustomerService(c).checkBalance();
    }

    public void addCustomer(Customer customer){
        this.repo.addCustomer(customer);
    }

    public boolean verify(String card, String pin){
        Customer currentCustomer = repo.getCustomerWithCard(card);
        if (currentCustomer == null) { System.out.println("Card not found."); return false; }
        if( currentCustomer.getFailAttempt() <= 0 ) {
            System.out.println("Max Attempt Reached!");
            return false;
        }
        if( currentCustomer.getPin().equals(pin) ){
            return true;
        }
        decreaseAttempt(card);
        System.out.println("Invalid pin. Please try again.");
        return false;
    }

}
