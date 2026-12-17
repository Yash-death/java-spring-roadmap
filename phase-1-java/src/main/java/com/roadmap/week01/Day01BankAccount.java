package com.roadmap.week01;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Week 1 - Day 1 (Monday): Classes, Constructors, Encapsulation & Money Safety.
 *
 * <p>Fresh-Start Check:
 * <ul>
 *   <li>Use {@link BigDecimal} instead of {@code double} for currency to avoid binary rounding bugs.</li>
 *   <li>Keep fields {@code private} and validate state inside constructors/methods (encapsulation).</li>
 * </ul>
 */
public class Day01BankAccount {

    private final String accountNumber;
    private final String holderName;
    private BigDecimal balance;

    public Day01BankAccount(String accountNumber, String holderName, BigDecimal initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number must not be blank");
        }
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Holder name must not be blank");
        }
        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;
    }

    public void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (this.balance.compareTo(amount) < 0) {
            throw new InsufficientFundsException(accountNumber, this.balance, amount);
        }
        this.balance = this.balance.subtract(amount);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Day01BankAccount that)) return false;
        return Objects.equals(accountNumber, that.accountNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNumber);
    }

    // TODO (Day 1 Exercise): Add a transferTo(Day01BankAccount target, BigDecimal amount) method
    // that rejects null/self-transfers and atomically withdraws from 'this' before depositing to 'target'.
}
