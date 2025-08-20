package com.hdfc.bankApp;

import com.hdfc.bankApp.Entities.*;
import com.hdfc.bankApp.enums.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.*;

public class Main {
    private static Map<String, Customer> customers = new HashMap<>();
    private static Map<String, Account> accounts = new HashMap<>();
    private static List<Transaction> transactions = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        while (true) {
            System.out.println("------Main Menu------");
            System.out.println("1. Register New Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Perform Transactions");
            System.out.println("4. View Account Details");
            System.out.println("5. View Transaction History");
            System.out.println("6. Simulate Concurrent Transfers");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> registerCustomer();
                case 2 -> createAccount();
                case 3 -> performTransactions();
                case 4 -> viewAccountDetails();
                case 5 -> viewTransactionHistory();
                case 6 -> simulateConcurrentTransfers();
                case 7 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void registerCustomer() {
        System.out.print("Enter Customer ID: ");
        String id = scanner.next();
        System.out.print("Enter Name: ");
        String name = scanner.next();
        System.out.print("Enter Email: ");
        String email = scanner.next();
        System.out.print("Enter Mobile: ");
        String mobile = scanner.next();
        System.out.print("Enter DOB (yyyy-mm-dd): ");
        String dob = scanner.next();
        try {
            Customer c = new Customer(id, name, email, mobile, LocalDate.parse(dob));
            customers.put(id, c);
            System.out.println("Customer registered: " + c);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void createAccount() {
        System.out.print("Enter Customer ID: ");
        String custId = scanner.next();
        System.out.print("Enter Account Type (SAVINGS/CURRENT): ");
        String type = scanner.next().toUpperCase();
        System.out.print("Enter Initial Balance: ");
        BigDecimal bal = scanner.nextBigDecimal();
        if (!customers.containsKey(custId)) {
            System.out.println("Customer not found.");
            return;
        }
        Account acc = type.equals("SAVINGS")
                ? new SavingsAccount(custId, bal)
                : new CurrentAccount(custId, bal);

        accounts.put(acc.getAccountNo(), acc);

        System.out.println("Account created for customer " + custId +
                " with Account No " + acc.getAccountNo() +
                " and balance ₹" + acc.getBalance());

    }

    private static void performTransactions() {
        System.out.print("Enter Account No: ");
        String accNo = scanner.next();
        Account acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.println("1. Deposit  2. Withdraw");
        int opt = scanner.nextInt();
        System.out.print("Enter Amount: ");
        BigDecimal amt = scanner.nextBigDecimal();
        try {
            if (opt == 1) {
                acc.deposit(amt);
                transactions.add(new Transaction(accNo, TransactionType.DEPOSIT, amt));
            } else {
                acc.withdraw(amt);
                transactions.add(new Transaction(accNo, TransactionType.WITHDRAWAL, amt));
            }
            System.out.println("Transaction successful. Balance: " + acc.getBalance());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAccountDetails() {
        System.out.print("Enter Account No: ");
        String accNo = scanner.next();
        Account acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.println("Account: " + acc.getAccountNo() + " | Balance: " + acc.getBalance() + " | Interest: " + acc.calculateInterest());
    }

    private static void viewTransactionHistory() {
        System.out.print("Enter Account No: ");
        String accNo = scanner.next();
        transactions.stream()
                .filter(t -> t.getAccountNo().equals(accNo))
                .sorted(Comparator.comparing(Transaction::getTimestamp))
                .forEach(System.out::println);
    }

    private static void simulateConcurrentTransfers() throws Exception {
        System.out.print("From Account: ");
        String from = scanner.next();
        System.out.print("To Account: ");
        String to = scanner.next();
        System.out.print("Amount: ");
        BigDecimal amt = scanner.nextBigDecimal();
        Account a1 = accounts.get(from);
        Account a2 = accounts.get(to);
        if (a1 == null || a2 == null) {
            System.out.println("Invalid accounts.");
            return;
        }
        ExecutorService executor = Executors.newFixedThreadPool(2);
        Future<Boolean> future = executor.submit(() -> {
            a1.withdraw(amt);
            a2.deposit(amt);
            transactions.add(new Transaction(from, TransactionType.TRANSFER, amt));
            return true;
        });
        future.get();
        executor.shutdown();
        System.out.println("Transfer successful.");
    }
}
