package com.hdfc.bankApp.Entities;

import com.hdfc.bankApp.enums.AccountType;
import java.math.BigDecimal;

public class SavingsAccount extends Account {
    private static final BigDecimal MIN_BALANCE = new BigDecimal("1000");
    private static final BigDecimal INTEREST_RATE = new BigDecimal("0.045");

    public SavingsAccount(String customerId, BigDecimal initialBalance) {
        super(customerId, initialBalance, AccountType.SAVINGS);
    }

    @Override
    public boolean canWithdraw(BigDecimal amount) {
        return balance.subtract(amount).compareTo(MIN_BALANCE) >= 0;
    }

    @Override
    public BigDecimal calculateInterest() {
        return balance.multiply(INTEREST_RATE);
    }
}

