
package com.training;

class Customer {
    int customerId;
    String name;
    String email;
    double balance = 0;

    Customer(int customerId, String name, String email, double balance) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    void withdraw(double amount) {
    if (amount <= 0) {
        System.out.println("Invalid withdrawal amount!");
    } 
    else if (amount > balance) {
        System.out.println("Insufficient balance!");
    } 
    else {
        balance = balance - amount;
        System.out.println("Withdrawal successful!");
    }
}
}

public class App {
    public static void main(String[] args) {

        Customer customer = new Customer(101, "Virat", "virat@gmail.com", 300.00);

        System.out.println("Customer ID: " + customer.customerId);
        System.out.println("Name: " + customer.name);
        System.out.println("Email: " + customer.email);
        System.out.println("Initial Balance: " + customer.balance);

        customer.deposit(500);

        System.out.println("Updated Balance: " + customer.balance);
        customer.withdraw(100);

        System.out.println("Updated Balance: " + customer.balance);
    }
}
