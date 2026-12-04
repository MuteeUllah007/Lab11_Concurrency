package task4;

import java.util.ArrayList;
import java.util.List;

/**
 * Lab Task 4: Bank Transaction System simulation.
 * Several client threads perform random deposits/withdrawals on one account.
 * Afterwards we verify: final = initial + deposited - withdrawn.
 */
public class Task4Main {

    public static void main(String[] args) throws InterruptedException {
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

        System.out.println("Initial balance : " + account.getInitialBalance());
        System.out.println("Total deposited : " + account.getTotalDeposited());
        System.out.println("Total withdrawn : " + account.getTotalWithdrawn());
        System.out.println("Expected balance: " + expected);
        System.out.println("Actual balance  : " + account.getBalance());
        System.out.println(expected == account.getBalance()
                ? "RESULT: balance is accurate." : "RESULT: MISMATCH!");
    }
}
