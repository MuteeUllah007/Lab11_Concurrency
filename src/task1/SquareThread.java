package task1;

/**
 * Thread subclass that prints the squares of the numbers 1 to 10.
 * Demonstrates thread creation by extending the Thread class.
 */
public class SquareThread extends Thread {

    public SquareThread() {
        super("SquareThread");
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("[Squares] " + i + "^2 = " + (i * i));
            try {
                Thread.sleep(50); // small delay to make interleaving visible
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
