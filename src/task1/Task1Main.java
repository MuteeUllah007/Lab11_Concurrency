package task1;

/**
 * Lab Task 1: Introduction to Multithreading.
 * Runs two threads concurrently: one prints 1..10, the other prints squares of 1..10.
 * The output of the two threads will interleave (order varies between runs).
 */
public class Task1Main {

    public static void main(String[] args) throws InterruptedException {
        // Thread 1: created from a Runnable
        Thread numbers = new Thread(new NumberTask(), "NumberThread");
        // Thread 2: created by extending Thread
        Thread squares = new SquareThread();

        numbers.start(); // start() launches a new thread; run() would NOT
        squares.start();

        // Wait for both threads to finish before the program ends
        numbers.join();
        squares.join();

        System.out.println("Both threads finished.");
    }
}
