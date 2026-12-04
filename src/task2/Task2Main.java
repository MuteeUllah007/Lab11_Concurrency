package task2;

/**
 * Lab Task 2: Thread Synchronization.
 * Three threads each increment a shared counter 100 times; the result must be 300.
 */
public class Task2Main {

    public static void main(String[] args) throws InterruptedException {
        // Synchronized counter: always 300
        Counter safe = new Counter();
        CounterRunner.runThreads(3, 100, safe::increment);
        System.out.println("Synchronized counter (expected 300): " + safe.getCount());

        // Optional demo of the race condition. With only 300 increments it may still
        // give 300 by luck, so we use a much bigger workload to make the bug visible.
        UnsafeCounter unsafe = new UnsafeCounter();
        CounterRunner.runThreads(3, 1_000_000, unsafe::increment);
        System.out.println("Unsynchronized counter (expected 3000000): "
                + unsafe.getCount());
    }
}
