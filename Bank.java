package com_bank;


import java.util.*;

public class Bank {
    private List<Account> accounts = new ArrayList<>();

    public void createAccount(int accNo, String name, double initialDeposit) {
        for (Account acc : accounts) {
            if (acc.getAccNo() == accNo) {
                System.out.println("❌ Account number already exists!");
                return;
            }
        }
        accounts.add(new Account(accNo, name, initialDeposit));
        System.out.println("✅ Account created successfully for " + name);
    }

    public Account findAccount(int accNo) {
        for (Account acc : accounts) {
            if (acc.getAccNo() == accNo)
                return acc;
        }
        System.out.println("❌ Account not found!");
        return null;
    }

    public void deposit(int accNo, double amount) {
        Account acc = findAccount(accNo);
        if (acc != null)
            acc.deposit(amount);
    }

    public void withdraw(int accNo, double amount) {
        Account acc = findAccount(accNo);
        if (acc != null)
            acc.withdraw(amount);
    }

    public void checkBalance(int accNo) {
        Account acc = findAccount(accNo);
        if (acc != null)
            System.out.println("💰 Current Balance: " + acc.getBalance());
    }

    public void displayAllAccounts() {
        System.out.println("\n=== All Customer Accounts ===");
        for (Account acc : accounts)
            acc.displayAccount();
    }
}

