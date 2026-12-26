package com.welntern.bank.main;

import com.welntern.bank.models.BankAccount;
import com.welntern.bank.services.Bank;
import java.util.Scanner;

public class BankingApp {
    public static void main(String[] args) {
        Bank bank = new Bank();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\n=== Banking System ===");
                System.out.println("1. Create Account (SAVINGS / CURRENT)");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transfer");
                System.out.println("5. Balance Inquiry");
                System.out.println("6. Account Statement");
                System.out.println("0. Exit");
                System.out.print("Choose: ");

                String choice = scanner.nextLine().trim();
                try {
                    switch (choice) {
                        case "1" -> {
                            System.out.print("Type (SAVINGS/CURRENT): ");
                            String type = scanner.nextLine();
                            System.out.print("Holder Name: ");
                            String name = scanner.nextLine();
                            System.out.print("Initial Deposit: ");
                            double amt = Double.parseDouble(scanner.nextLine().trim());
                            BankAccount acc = bank.createAccount(type, name, amt);
                            System.out.println("Created account: " + acc.getAccountNumber());
                        }
                        case "2" -> {
                            System.out.print("Account No: ");
                            String accNo = scanner.nextLine();
                            System.out.print("Amount: ");
                            double amt = Double.parseDouble(scanner.nextLine().trim());
                            bank.deposit(accNo, amt);
                            System.out.println("Deposit successful.");
                        }
                        case "3" -> {
                            System.out.print("Account No: ");
                            String accNo = scanner.nextLine();
                            System.out.print("Amount: ");
                            double amt = Double.parseDouble(scanner.nextLine().trim());
                            bank.withdraw(accNo, amt);
                            System.out.println("Withdrawal successful.");
                        }
                        case "4" -> {
                            System.out.print("From Account: ");
                            String from = scanner.nextLine();
                            System.out.print("To Account: ");
                            String to = scanner.nextLine();
                            System.out.print("Amount: ");
                            double amt = Double.parseDouble(scanner.nextLine().trim());
                            bank.transfer(from, to, amt);
                            System.out.println("Transfer successful.");
                        }
                        case "5" -> {
                            System.out.print("Account No: ");
                            BankAccount acc = bank.getAccount(scanner.nextLine());
                            System.out.printf("Balance: %.2f%n", acc.getBalance());
                        }
                        case "6" -> {
                            System.out.print("Account No: ");
                            BankAccount acc = bank.getAccount(scanner.nextLine());
                            System.out.print(acc.getStatement());
                        }
                        case "0" -> running = false;
                        default -> System.out.println("Invalid option.");
                    }
                } catch (RuntimeException e) {
                    System.out.println("Transaction failed: " + e.getMessage());
                }
            }
        }
    }
}