package task1;

/**
 * Runnable that prints the numbers 1 to 10.
 * Demonstrates thread creation using the Runnable interface.
 */
public class NumberTask implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("[Numbers] " + i);
            pause(); // small delay so the interleaving with the other thread is visible
        }
    }

    /** Sleeps briefly to let the other thread get CPU time. */
    private static void pause() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // restore interrupt flag
        }
    }
}
