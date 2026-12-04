package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import task4.BankAccount;
import task4.ClientThread;

/** JUnit 5 tests for Lab Task 4 (thread-safe bank account). */
class Task4BankAccountTest {

    /** A deposit increases the balance. */
    @Test
    void depositIncreasesBalance() {
        BankAccount account = new BankAccount(100);
        account.deposit(50);
        assertEquals(150, account.getBalance());
    }

    /** A withdrawal with enough funds succeeds and reduces the balance. */
    @Test
    void withdrawWithEnoughFundsSucceeds() {
        BankAccount account = new BankAccount(100);
        assertTrue(account.withdraw(40));
        assertEquals(60, account.getBalance());
    }

    /** Withdrawing more than the balance fails and leaves the balance unchanged. */
    @Test
    void insufficientFundsWithdrawalFails() {
        BankAccount account = new BankAccount(100);
        assertFalse(account.withdraw(1000));
        assertEquals(100, account.getBalance());
    }

    /** Zero or negative amounts are rejected. */
    @Test
    void invalidAmountsAreRejected() {
        BankAccount account = new BankAccount(100);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-5));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0));
    }

    /** After random concurrent transactions: final = initial + deposits - withdrawals. */
    @Test
    void balanceIsConsistentAfterRandomTransactions() throws InterruptedException {
        BankAccount account = new BankAccount(1000);
        List<ClientThread> clients = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            clients.add(new ClientThread("Client-" + i, account, 1000, i));
        }
        clients.forEach(Thread::start);
        for (ClientThread c : clients) {
            c.join();
        }
        int expected = account.getInitialBalance()
                + account.getTotalDeposited() - account.getTotalWithdrawn();
        assertEquals(expected, account.getBalance());
    }

    /** Concurrent withdrawals must never overdraw: 500 / 10 = exactly 50 successes. */
    @Test
    void balanceNeverGoesNegative() throws InterruptedException {
        BankAccount account = new BankAccount(500);
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Thread t = new Thread(() -> {
                for (int j = 0; j < 100; j++) {
                    account.withdraw(10);
                }
            });
            threads.add(t);
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }
        assertEquals(0, account.getBalance());
    }
}
