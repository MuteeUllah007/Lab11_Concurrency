package task3;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Wraps a CopyOnWriteArrayList shared by several reader and writer threads.
 * CopyOnWriteArrayList is thread-safe without explicit synchronization:
 * every write copies the underlying array, so readers/iterators never see
 * a half-updated list and never throw ConcurrentModificationException.
 */
public class SharedListDemo {

    private final List<Integer> sharedList = new CopyOnWriteArrayList<>();

    /** Writer: adds 'count' numbers starting from 'start'. */
    public Runnable writer(int start, int count) {
        return () -> {
            for (int i = 0; i < count; i++) {
                sharedList.add(start + i);
            }
        };
    }

    /** Reader: repeatedly iterates over the list while writers modify it. */
    public Runnable reader(int rounds) {
        return () -> {
            for (int r = 0; r < rounds; r++) {
                long sum = 0;
                // Iterating a snapshot: safe even though writers are adding concurrently
                for (int value : sharedList) {
                    sum += value;
                }
                if (r == rounds - 1) {
                    System.out.println(Thread.currentThread().getName()
                            + " last read sum = " + sum);
                }
            }
        };
    }

    public List<Integer> getList() {
        return sharedList;
    }
}
