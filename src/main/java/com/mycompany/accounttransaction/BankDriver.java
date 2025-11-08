/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.accounttransaction;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author victo
 */
public class BankDriver {
    public static void main(String[] args){
        BankAccount account = new BankAccount();//create new BankAccount object
        System.out.println("Initial Balance: " + account.getBalance());
        
        account.deposit(100.0);//call deposit
        System.out.println("Balance after deposit: " + account.getBalance());
        
        try{
            account.withdraw(150.0);
            System.out.println("Withdrawal successful. New Balance: " + account.getBalance());
            
            //print exception message
        } catch (InsufficientFundsException e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            
            //catch unchecked exception
        } catch (IllegalArgumentException e){
            System.err.println("Input Error: " + e.getMessage());
        }
        
        //print final balance
        System.out.println("Initial Balance: " + account.getBalance());
    }
}
