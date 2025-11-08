/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.accounttransaction;

/**
 *
 * @author victo
 */
/**
 * BankAccount class implementing encapsulation and exception handling.
 */
public class BankAccount {
    
    // Encapsulation: Field is private
    private double balance;

    public BankAccount() {
        this.balance = 0.0;
    }
    
    public double getBalance(){
        return balance;
    }
    
    // Public access and using UNCHECKED exception for faulty argument
    public void deposit(double amount) {
        // Use IllegalArgumentException (unchecked) for bad input
        if (amount <= 0.0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
    }
    
    // Public access and declaring CHECKED exception for recoverable error
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0.0) {
             throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        
        if (balance >= amount) {
            balance -= amount;
        } else {
            // Throw the custom CHECKED exception
            throw new InsufficientFundsException("Withdrawal failed. Requested amount: " + amount + 
                ", Current balance: " + balance);
        }
    }
}
