package com.roadmap.week01;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class Week01ReviewTest {

    @Test
    void depositAndWithdrawUpdateBalanceSafely() {
        Day01BankAccount account = new Day01BankAccount("ACC-101", "Alice", new BigDecimal("1000.00"));
        account.deposit(new BigDecimal("250.50"));
        account.withdraw(new BigDecimal("100.00"));

        assertEquals(0, new BigDecimal("1150.50").compareTo(account.getBalance()));
    }

    @Test
    void withdrawBeyondBalanceThrowsInsufficientFunds() {
        Day01BankAccount account = new Day01BankAccount("ACC-101", "Alice", new BigDecimal("100.00"));

        InsufficientFundsException ex = assertThrows(
                InsufficientFundsException.class,
                () -> account.withdraw(new BigDecimal("500.00"))
        );
        assertEquals("ACC-101", ex.getAccountNumber());
    }

    @Test
    void javaPassesObjectReferencesByValue() {
        Day01BankAccount account = new Day01BankAccount("ACC-101", "Alice", new BigDecimal("100.00"));

        Day04CoreGotchas.tryReassignReference(account);
        assertEquals("ACC-101", account.getAccountNumber());

        Day04CoreGotchas.depositThroughReference(account, new BigDecimal("25.00"));
        assertEquals(0, new BigDecimal("125.00").compareTo(account.getBalance()));
    }

    @Test
    void accountKeyWorksCorrectlyInHashSet() {
        Set<Day04CoreGotchas.AccountKey> keys = new HashSet<>();
        keys.add(new Day04CoreGotchas.AccountKey("BANK01", "ACC-101"));

        assertTrue(keys.contains(new Day04CoreGotchas.AccountKey("BANK01", "ACC-101")));
    }

    @Test
    void feePolicyCalculatesTotalWithDefaultMethod() {
        Day04CoreGotchas.FeePolicy flat = Day04CoreGotchas.FeePolicy.flatFee(new BigDecimal("15.00"));
        assertEquals(0, new BigDecimal("115.00").compareTo(flat.totalWithFee(new BigDecimal("100.00"))));
    }
}
