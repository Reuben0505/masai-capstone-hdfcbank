package com.hdfc.bankApp.Entities;
import com.hdfc.bankApp.enums.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    private String accountNo;
    private TransactionType type;
    private BigDecimal amount;
    private LocalDateTime timestamp;

    public Transaction(String accountNo, TransactionType type, BigDecimal amount) {
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public String getAccountNo() { return accountNo; }
    public TransactionType getType() { return type; }
    public BigDecimal getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return type + " - " + amount + " at " + timestamp;
    }
}

