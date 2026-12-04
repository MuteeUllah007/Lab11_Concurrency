package task2;

/**
 * Same counter but WITHOUT synchronization.
 * Used only to demonstrate the race condition (count++ is read-modify-write, not atomic).
 */
public class UnsafeCounter {
    private int count = 0;

    public void increment() {
        count++; // race condition: two threads may read the same value
    }

    public int getCount() {
        return count;
    }
}
