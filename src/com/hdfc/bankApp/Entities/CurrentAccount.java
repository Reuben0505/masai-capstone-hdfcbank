package com.hdfc.bankApp.Entities;

import com.hdfc.bankApp.enums.AccountType;
import java.math.BigDecimal;

public class CurrentAccount extends Account {

    public CurrentAccount(String customerId, BigDecimal initialBalance) {
        super(customerId, initialBalance, AccountType.CURRENT);
    }

    @Override
    public boolean canWithdraw(BigDecimal amount) {
        return balance.compareTo(amount) >= 0;
    }

    @Override
    public BigDecimal calculateInterest() {
        return BigDecimal.ZERO;
    }
}
