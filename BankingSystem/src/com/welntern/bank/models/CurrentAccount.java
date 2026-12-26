package com.welntern.bank.models;

public class CurrentAccount extends BankAccount {
    public static final double OVERDRAFT_LIMIT = 5000.0;

    public CurrentAccount(String accountNumber, String holderName, double initialDeposit) {
        super(accountNumber, holderName, initialDeposit);
    }

    @Override
    public void withdraw(double amount) {
        validatePositive(amount);
        if (balance - amount < -OVERDRAFT_LIMIT) {
            throw new IllegalStateException(
                    "Withdrawal denied: exceeds overdraft limit of " + OVERDRAFT_LIMIT
            );
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, balance));
    }

    @Override
    public String getAccountType() {
        return "CURRENT";
    }
}