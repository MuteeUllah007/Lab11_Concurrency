package task2;

import java.util.ArrayList;
import java.util.List;

/**
 * Helper that runs N threads, each calling the given action a fixed number of times.
 * Reused by Task2Main and the tests.
 */
public class CounterRunner {

    /**
     * Starts 'threadCount' threads; each runs 'action' 'timesEach' times; waits for all.
     */
    public static void runThreads(int threadCount, int timesEach, Runnable action)
            throws InterruptedException {
        List<Thread> threads = new ArrayList<>();
        for (int t = 0; t < threadCount; t++) {
            Thread th = new Thread(() -> {
                for (int i = 0; i < timesEach; i++) {
                    action.run();
                }
            }, "Worker-" + t);
            threads.add(th);
            th.start();
        }
        for (Thread th : threads) {
            th.join(); // wait so the final value is read only after all threads finish
        }
    }
}
