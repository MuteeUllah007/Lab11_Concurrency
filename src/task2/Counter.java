package task2;

/**
 * A counter shared between threads.
 * increment() is synchronized so only one thread can update the value at a time.
 */
public class Counter {
    private int count = 0;

    /** Thread-safe increment: the intrinsic lock on 'this' makes count++ atomic. */
    public synchronized void increment() {
        count++;
    }

    /** Thread-safe read. */
    public synchronized int getCount() {
        return count;
    }
}
