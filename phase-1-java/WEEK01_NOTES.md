# Week 1 Phone Concept Cards: Core Java Fresh Review

> **How to use on your phone (10 mins):** Read one Day card during a break or commute. When you open your laptop, jump straight to the **Laptop Action** without re-reading.

---

## Day 1 (Mon): Classes, Encapsulation & Money Safety

### 3-Min Fresh-Start Check
- **Why start here?** Even in Java 17 projects, framework bugs often come from mutable fields or floating-point rounding.
- **Misconception Check**: *Is `double` safe for bank balances?*
  - **No!** `0.1 + 0.2 == 0.30000000000000004` in IEEE-754 binary floating point. Always use `BigDecimal` for money.

### 7-Min Concept Card
- **Encapsulation** means fields are `private` and can only change through validated methods (`deposit`, `withdraw`), so an account can never enter an invalid negative state.
- **Constructor Validation**: Validate invariants (`accountNumber`, `initialBalance >= 0`) at object creation time ("fail fast").

```java
// Prefer BigDecimal with String constructor for exact decimal money
BigDecimal balance = new BigDecimal("1000.00");
balance = balance.add(new BigDecimal("250.50")); // BigDecimal is immutable!
```

### Laptop Action (20 mins)
- Open `src/main/java/com/roadmap/week01/Day01BankAccount.java`.
- Implement the `// TODO (Day 1 Exercise)` `transferTo(...)` method and verify it in `Week01QuickCheck.java`.

---

## Day 2 (Tue): Inheritance vs. Composition & Polymorphism

### 3-Min Previous-Topic Recap & Check
- **Yesterday**: Encapsulation protects invariants inside private fields, and `BigDecimal` prevents money rounding errors.
- **Misconception Check**: *If `SavingsAccount` needs fee calculation, should it always `extend` a `FeeCalculator` class?*
  - **No!** Use **Inheritance (`extends`)** only for true *"is-a"* relationships (`SavingsAccount` *is a* `BankAccount`). Use **Composition (`has-a`)** for behaviors like fee policies or notifications so you can swap them without breaking hierarchies.

### 7-Min Concept Card
- **Method Overloading** (compile-time): Same method name, different parameter list (`deposit(BigDecimal)` vs `deposit(BigDecimal, String note)`).
- **Method Overriding** (runtime polymorphism): Subclass provides its own implementation of a parent method (`@Override`), resolved by the *actual object type* at runtime.

### Laptop Action (20 mins)
- Create a `SavingsAccount` (or composition wrapper) and test polymorphic behavior on `Day04CoreGotchas.java` (`// TODO (Day 2-3 Exercise)`).

---

## Day 3 (Wed): Abstract Classes vs. Interfaces

### 3-Min Previous-Topic Recap & Check
- **Yesterday**: Composition (*has-a*) beats deep inheritance chains; `@Override` decides behavior at runtime.
- **Misconception Check**: *Can a Java 17 interface contain method bodies?*
  - **Yes!** Since Java 8, interfaces support `default` and `static` helper methods (and Java 9+ supports `private` helper methods), though they still cannot hold instance state fields.

### 7-Min Concept Card
| Use an **Interface** when... | Use an **Abstract Class** when... |
| :--- | :--- |
| Defining a capability/contract (`FeePolicy`, `List`, `JpaRepository`) | Sharing common mutable state/fields across tightly related subclasses |
| A class may implement multiple contracts | You want constructors or `protected` helper state |

*Spring Preview*: Almost every Spring `@Service` and `Repository` leans on **interfaces** + composition!

### Laptop Action (20 mins)
- In `Day04CoreGotchas.java`, add a `PercentageFeePolicy` implementing `FeePolicy` and assert `totalWithFee(...)` in `Week01QuickCheck.java`.

---

## Day 4 (Thu): Pass-by-Value, `StringBuilder` & `equals`/`hashCode`

### 3-Min Previous-Topic Recap & Check
- **Yesterday**: Interfaces define contracts (and can have `default`/`static` methods); Spring relies heavily on interfaces.
- **Misconception Check**: *Does Java pass objects by reference?*
  - **No!** Java is **100% pass-by-value**. For objects, Java passes a *copy of the reference*. Reassigning the parameter (`account = new ...`) never changes the caller's variable, though mutating fields through that reference does.

### 7-Min Concept Card
1. **`String` is immutable**: Never concatenate inside a loop (`s += x`); use `StringBuilder`.
2. **`equals()` + `hashCode()` contract**: If `a.equals(b)` is `true`, `a.hashCode() == b.hashCode()` **must** be `true`. Missing `hashCode()` breaks `HashSet` and `HashMap` lookups!

```java
// Equal AccountKeys MUST produce identical hashCodes
@Override
public int hashCode() {
    return Objects.hash(bankCode, accountNumber);
}
```

### Laptop Action (20 mins)
- Step through `Day04CoreGotchas.java` and `Week01QuickCheck.java`. Try temporarily commenting out `hashCode()` on `AccountKey` to watch the `HashSet` assertion fail, then restore it!

---

## Day 5 (Fri): Exceptions & Weekly Synthesis

### 3-Min Previous-Topic Recap & Check
- **Yesterday**: Java passes object references by value; `equals()` and `hashCode()` must always be paired; loops need `StringBuilder`.
- **Misconception Check**: *Should domain errors like `InsufficientFundsException` be checked (`extends Exception`) or unchecked (`extends RuntimeException`)?*
  - **Unchecked (`RuntimeException`)** in modern Java & Spring! Spring `@Transactional` automatically rolls back database transactions on unchecked exceptions, whereas checked exceptions do **not** roll back by default.

### 7-Min Concept Card
- **Always use `try-with-resources`** for files, streams, and DB connections (`AutoCloseable`) so resources close even when exceptions occur.
- **3 Friday Interview Checks** (answer out loud in 60 seconds):
  1. Why is `BigDecimal` preferred over `double` in banking?
  2. What happens if you override `equals()` without `hashCode()`?
  3. Why is Java strictly pass-by-value?

### Laptop Action (20 mins)
- Review `InsufficientFundsException.java`, finish any leftover Week 1 `// TODO`s, run `Week01QuickCheck`, and push your Week 1 wrap-up commit!
