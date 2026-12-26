package com.welntern.bank.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class BankAccount {
    private final String accountNumber;
    private final String holderName;
    protected double balance;
    protected final List<Transaction> transactions = new ArrayList<>();

    protected BankAccount(String accountNumber, String holderName, double initialDeposit) {
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Account holder name is required.");
        }
        if (initialDeposit < 0) {
            throw new IllegalArgumentException("Initial deposit cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.holderName = holderName.trim();
        this.balance = initialDeposit;
        if (initialDeposit > 0) {
            transactions.add(new Transaction("OPENING", initialDeposit, balance));
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public void deposit(double amount) {
        validatePositive(amount);
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, balance));
    }

    public abstract void withdraw(double amount);

    public void transferTo(BankAccount target, double amount) {
        if (target == null) {
            throw new IllegalArgumentException("Target account does not exist.");
        }
        if (target == this) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }
        validatePositive(amount);
        this.withdraw(amount);
        try {
            target.deposit(amount);
        } catch (RuntimeException e) {
            // Roll back withdrawal if deposit fails
            this.balance += amount;
            this.transactions.add(new Transaction("REFUND", amount, this.balance));
            throw e;
        }
    }

    public String getStatement() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Account: %s (%s) | Holder: %s | Balance: %.2f%n",
                accountNumber, getAccountType(), holderName, balance));
        for (Transaction t : transactions) {
            sb.append("  ").append(t).append("\n");
        }
        return sb.toString();
    }

    protected void validatePositive(double amount) {
        if (amount <= 0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new IllegalArgumentException("Amount must be a positive number.");
        }
    }

    public abstract String getAccountType();
}