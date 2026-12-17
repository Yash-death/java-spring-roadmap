package com.roadmap.week01;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * Zero-dependency smoke verification runner for Week 1 Core Java Review.
 * Run with: {@code javac -d out src/main/java/com/roadmap/week01/*.java && java -ea -cp out com.roadmap.week01.Week01QuickCheck}
 */
public class Week01QuickCheck {

    public static void main(String[] args) {
        // 1. Encapsulation & BigDecimal safety
        Day01BankAccount alice = new Day01BankAccount("ACC-101", "Alice", new BigDecimal("1000.00"));
        alice.deposit(new BigDecimal("250.50"));
        alice.withdraw(new BigDecimal("100.00"));
        assert alice.getBalance().compareTo(new BigDecimal("1150.50")) == 0 : "Unexpected balance";

        // 2. Custom unchecked exception on overdraft
        boolean threwInsufficient = false;
        try {
            alice.withdraw(new BigDecimal("5000.00"));
        } catch (InsufficientFundsException ex) {
            threwInsufficient = "ACC-101".equals(ex.getAccountNumber());
        }
        assert threwInsufficient : "Expected InsufficientFundsException";

        // 3. Pass-by-value misconception check
        Day04CoreGotchas.tryReassignReference(alice);
        assert "ACC-101".equals(alice.getAccountNumber()) : "Caller reference must remain ACC-101";
        Day04CoreGotchas.depositThroughReference(alice, new BigDecimal("49.50"));
        assert alice.getBalance().compareTo(new BigDecimal("1200.00")) == 0 : "Expected mutated balance";

        // 4. Interface default + static method check
        Day04CoreGotchas.FeePolicy policy = Day04CoreGotchas.FeePolicy.flatFee(new BigDecimal("15.00"));
        assert policy.totalWithFee(new BigDecimal("100.00")).compareTo(new BigDecimal("115.00")) == 0;

        // 5. equals() + hashCode() contract in HashSet
        Set<Day04CoreGotchas.AccountKey> keys = new HashSet<>();
        keys.add(new Day04CoreGotchas.AccountKey("TCSB", "ACC-101"));
        assert keys.contains(new Day04CoreGotchas.AccountKey("TCSB", "ACC-101"))
                : "HashSet lookup must succeed when equals & hashCode match";

        // 6. StringBuilder CSV formatting
        assert "TXN1,TXN2,TXN3".equals(Day04CoreGotchas.buildStatementCsv("TXN1", "TXN2", "TXN3"));

        System.out.println("Week01QuickCheck passed all 6 Core Java review assertions!");
    }
}
