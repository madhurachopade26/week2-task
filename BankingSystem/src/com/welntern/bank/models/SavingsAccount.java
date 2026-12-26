package com.welntern.bank.models;

public class SavingsAccount extends BankAccount {
    public static final double MIN_BALANCE = 1000.0;

    public SavingsAccount(String accountNumber, String holderName, double initialDeposit) {
        super(accountNumber, holderName, initialDeposit);
        if (initialDeposit < MIN_BALANCE) {
            throw new IllegalArgumentException("Savings account requires minimum balance of " + MIN_BALANCE);
        }
    }

    @Override
    public void withdraw(double amount) {
        validatePositive(amount);
        if (balance - amount < MIN_BALANCE) {
            throw new IllegalStateException(
                    "Withdrawal denied: must maintain minimum balance of " + MIN_BALANCE
            );
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, balance));
    }

    @Override
    public String getAccountType() {
        return "SAVINGS";
    }
}