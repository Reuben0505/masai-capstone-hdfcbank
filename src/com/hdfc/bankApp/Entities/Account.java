package com.hdfc.bankApp.Entities;

import com.hdfc.bankApp.enums.AccountType;
import java.math.BigDecimal;
import java.time.Instant;

public abstract class Account {
    protected final String accountNo;
    protected final String customerId;   // Changed to String
    protected BigDecimal balance;
    protected final AccountType type;

    public Account(String customerId, BigDecimal initialBalance, AccountType type) {
        this.accountNo = "ACC" + Instant.now().toEpochMilli(); // Auto-generate
        this.customerId = customerId;
        this.balance = initialBalance;
        this.type = type;
    }

    public String getAccountNo() { return accountNo; }
    public String getCustomerId() { return customerId; }
    public BigDecimal getBalance() { return balance; }
    public AccountType getType() { return type; }

    public abstract BigDecimal calculateInterest();
    public abstract boolean canWithdraw(BigDecimal amount);

    public synchronized void deposit(BigDecimal amount) {
        balance = balance.add(amount);
    }

    public synchronized void withdraw(BigDecimal amount) {
        if (canWithdraw(amount)) balance = balance.subtract(amount);
        else throw new RuntimeException("Insufficient funds or constraints violated");
    }

    @Override
    public String toString() {
        return "\n=== Account Details ===\n" +
                " Account Type   : " + type + "\n" +
                " Account No     : " + accountNo + "\n" +
                " Customer ID    : " + customerId + "\n" +
                " Balance        : ₹" + balance + "\n" +
                " Interest Earned: ₹" + calculateInterest() + "\n";
    }
}
