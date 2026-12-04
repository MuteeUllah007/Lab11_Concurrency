package task4;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Thread-safe bank account.
 * The balance is an AtomicInteger, so reads/updates are atomic without locking.
 * withdraw() uses a compare-and-set loop so the balance can never go negative,
 * even when several threads withdraw at the same time.
 */
public class BankAccount {

    private final AtomicInteger balance;
    private final AtomicInteger totalDeposited = new AtomicInteger(0);
    private final AtomicInteger totalWithdrawn = new AtomicInteger(0);
    private final int initialBalance;

    public BankAccount(int initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.initialBalance = initialBalance;
        this.balance = new AtomicInteger(initialBalance);
    }

    /** Adds money to the account. */
    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance.addAndGet(amount);
        totalDeposited.addAndGet(amount);
    }

    /**
     * Removes money if enough funds exist.
     * @return true if the withdrawal succeeded, false if funds were insufficient
     */
    public boolean withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive");
        }
        while (true) {
            int current = balance.get();
            if (current < amount) {
                return false; // insufficient funds
            }
            // Only update if no other thread changed the balance in the meantime
            if (balance.compareAndSet(current, current - amount)) {
                totalWithdrawn.addAndGet(amount);
                return true;
            }
            // otherwise another thread interfered: retry
        }
    }

    public int getBalance()        { return balance.get(); }
    public int getInitialBalance() { return initialBalance; }
    public int getTotalDeposited() { return totalDeposited.get(); }
    public int getTotalWithdrawn() { return totalWithdrawn.get(); }
}
