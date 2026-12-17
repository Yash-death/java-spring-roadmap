package com.roadmap.week01;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Week 1 - Days 2 to 4: Polymorphism, Interfaces & Core Java Misconception Checks.
 *
 * <p>Includes runnable demonstrations of:
 * <ul>
 *   <li>Interface default/static methods vs. concrete implementations (Day 3).</li>
 *   <li>Pass-by-value semantics for object references (Day 4).</li>
 *   <li>{@code StringBuilder} vs. {@code String} concatenation and {@code equals}/{@code hashCode} (Day 4).</li>
 * </ul>
 */
public final class Day04CoreGotchas {

    private Day04CoreGotchas() {
    }

    /** Day 3: Interface with a default method and static factory helper. */
    public interface FeePolicy {
        BigDecimal calculateFee(BigDecimal amount);

        default BigDecimal totalWithFee(BigDecimal amount) {
            return amount.add(calculateFee(amount));
        }

        static FeePolicy flatFee(BigDecimal fee) {
            return amount -> fee;
        }
    }

    /** Day 4 Misconception Check: Reassigning a parameter reference does NOT change the caller's variable. */
    public static void tryReassignReference(Day01BankAccount account) {
        account = new Day01BankAccount("ACC-999", "Shadow", BigDecimal.TEN);
    }

    /** Day 4: Mutating the object through the copied reference DOES mutate the caller's object. */
    public static void depositThroughReference(Day01BankAccount account, BigDecimal amount) {
        account.deposit(amount);
    }

    /** Day 4: Use StringBuilder in loops instead of String += to avoid O(n^2) allocations. */
    public static String buildStatementCsv(String... entries) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < entries.length; i++) {
            if (i > 0) sb.append(',');
            sb.append(entries[i]);
        }
        return sb.toString();
    }

    /**
     * Day 4 Misconception Check: Always implement BOTH equals() and hashCode() for HashSet/HashMap keys.
     */
    public static final class AccountKey {
        private final String bankCode;
        private final String accountNumber;

        public AccountKey(String bankCode, String accountNumber) {
            this.bankCode = Objects.requireNonNull(bankCode);
            this.accountNumber = Objects.requireNonNull(accountNumber);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof AccountKey that)) return false;
            return bankCode.equals(that.bankCode) && accountNumber.equals(that.accountNumber);
        }

        @Override
        public int hashCode() {
            return Objects.hash(bankCode, accountNumber);
        }
    }

    // TODO (Day 2-3 Exercise): Create a SavingsAccount subclass or composition wrapper that applies
    // an interest rate, and implement a PercentageFeePolicy implementing FeePolicy.
}
