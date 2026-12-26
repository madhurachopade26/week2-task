package com.welntern.bank.services;

import com.welntern.bank.models.BankAccount;
import com.welntern.bank.models.CurrentAccount;
import com.welntern.bank.models.SavingsAccount;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class Bank {
    private final Map<String, BankAccount> accounts = new HashMap<>();
    private final AtomicInteger seq = new AtomicInteger(1000);

    public BankAccount createAccount(String type, String holderName, double initialDeposit) {
        String accNo = "ACC" + seq.incrementAndGet();
        BankAccount account = switch (type.trim().toUpperCase()) {
            case "SAVINGS" -> new SavingsAccount(accNo, holderName, initialDeposit);
            case "CURRENT" -> new CurrentAccount(accNo, holderName, initialDeposit);
            default -> throw new IllegalArgumentException("Unsupported account type: " + type);
        };
        accounts.put(accNo, account);
        return account;
    }

    public BankAccount getAccount(String accountNumber) {
        BankAccount acc = accounts.get(accountNumber.trim().toUpperCase());
        if (acc == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }
        return acc;
    }

    public void deposit(String accountNumber, double amount) {
        getAccount(accountNumber).deposit(amount);
    }

    public void withdraw(String accountNumber, double amount) {
        getAccount(accountNumber).withdraw(amount);
    }

    public void transfer(String fromAcc, String toAcc, double amount) {
        BankAccount source = getAccount(fromAcc);
        BankAccount target = getAccount(toAcc);
        source.transferTo(target, amount);
    }
}