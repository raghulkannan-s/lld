package com.atm.service;

import com.atm.model.Customer;

public class CustomerService {

    Customer customer;

    public CustomerService(Customer customer) {
        this.customer = customer;
    }

    public boolean deposit(double deposit){
        if( deposit <= 0 ){
            System.out.println("Invalid Amount");
            return false;
        }
        boolean res = customer.deposit(deposit);
        if (res) System.out.println("Cash deposited successfully");
        return res;
    }

    public boolean withdraw(double withdrawMoney){
        if( withdrawMoney <= 0 ){
            System.out.println("Invalid Amount");
            return false;
        }
        if( withdrawMoney > customer.getBalance() ){
            System.out.println("Insufficient balance");
            return false;
        }
        boolean res = customer.withdraw(withdrawMoney);
        if (res) System.out.println("Cash withdrawn successfully");
        return res;
    }

    public void checkBalance(){
        System.out.println("Current Balance: " + customer.getBalance());
    }

    public void decreaseAttempt(){
        customer.failAttempt--;
    }

    public int getFailAttempt(){
        return customer.failAttempt;
    }

    @Override
    public String toString() {
        return "Customer [A/C Number=" + customer.ACNumber + ", name=" + customer.name + ", card="
                + customer.card + ", BALANCE=" + customer.BALANCE + ", failAttempt=" + customer.failAttempt + "]";
    }

}
