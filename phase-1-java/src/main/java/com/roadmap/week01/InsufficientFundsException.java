package com.roadmap.week01;

/**
 * Week 1 - Day 5 (Friday): Custom Domain Exceptions.
 *
 * <p>Recap Check: Use unchecked ({@link RuntimeException}) for domain/business rule violations
 * in modern Java & Spring (especially because Spring {@code @Transactional} rolls back on
 * unchecked exceptions by default).
 */
public class InsufficientFundsException extends RuntimeException {

    private final String accountNumber;

    public InsufficientFundsException(String accountNumber, Object currentBalance, Object requested) {
        super("Insufficient funds in account " + accountNumber
                + ": balance=" + currentBalance + ", requested=" + requested);
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}
