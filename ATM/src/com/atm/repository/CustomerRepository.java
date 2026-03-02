package com.atm.repository;

import com.atm.model.Customer;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {
    
    List<Customer> customers = new ArrayList<>();

    public Customer getCustomerWithAC(String ACNumber){
        Customer currentCustomer = null;
        for( Customer c : customers ){
            if( c.getAccountNumber().equals(ACNumber) ){
                currentCustomer = c;
                break;
            }
        }
        return currentCustomer;
    }

    public Customer getCustomerWithCard(String card){
        Customer currentCustomer = null;
        for( Customer c : customers ){
            if( c.getCard().equals(card) ){
                currentCustomer = c;
                break;
            }
        }
        return currentCustomer;
    }

    public String getAccountNumber(String card){
        Customer customer = getCustomerWithCard(card);
        if (customer == null) return null;
        return customer.getAccountNumber();
    }


    public boolean deposit( String ACNumber, double cash ){
        Customer customer = getCustomerWithAC(ACNumber);
        return customer.deposit(cash);
    }


    public boolean withdraw( String ACNumber, double cash ){
        Customer customer = getCustomerWithAC(ACNumber);
        return customer.withdraw(cash);
    }

    public double getBalance(String ACNumber){
        Customer customer =  getCustomerWithAC(ACNumber);
        return customer.getBalance();
    }

    public void decreaseAttempt(String card){
        Customer customer = getCustomerWithCard(card);
        customer.decreaseAttempt();
    }

    public void addCustomer(Customer customer){
        customers.add(customer);
    }


}
