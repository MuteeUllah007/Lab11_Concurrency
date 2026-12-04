package task4;

import java.util.Random;

/**
 * A bank client: performs a number of random deposit/withdraw operations.
 */
public class ClientThread extends Thread {

    private final BankAccount account;
    private final int operations;
    private final Random random;

    public ClientThread(String name, BankAccount account, int operations, long seed) {
        super(name);
        this.account = account;
        this.operations = operations;
        this.random = new Random(seed); // seeded so runs can be reproduced
    }

    @Override
    public void run() {
        for (int i = 0; i < operations; i++) {
            int amount = random.nextInt(100) + 1; // 1..100
            if (random.nextBoolean()) {
                account.deposit(amount);
            } else {
                account.withdraw(amount); // may fail if funds are insufficient; that is fine
            }
        }
    }
}
