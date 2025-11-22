package com_bank;



import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        int choice;

        do {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Deposit: ");
                    double balance = sc.nextDouble();
                    bank.createAccount(accNo, name, balance);
                    break;

                case 2:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter Deposit Amount: ");
                    double depAmt = sc.nextDouble();
                    bank.deposit(accNo, depAmt);
                    break;

                case 3:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter Withdraw Amount: ");
                    double withAmt = sc.nextDouble();
                    bank.withdraw(accNo, withAmt);
                    break;

                case 4:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();
                    bank.checkBalance(accNo);
                    break;

                case 5:
                    bank.displayAllAccounts();
                    break;

                case 6:
                    System.out.println("👋 Thank you for using our Bank!");
                    break;

                default:
                    System.out.println("❌ Invalid choice!");
            }

        } while (choice != 6);
        sc.close();
    }
}

