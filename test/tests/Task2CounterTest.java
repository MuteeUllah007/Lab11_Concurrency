package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import task2.Counter;
import task2.CounterRunner;

/** JUnit 5 tests for Lab Task 2 (synchronized counter). */
class Task2CounterTest {

    /** A new counter starts at zero. */
    @Test
    void startsAtZero() {
        assertEquals(0, new Counter().getCount());
    }

    /** Single thread, no concurrency: 100 increments give 100. */
    @Test
    void singleThreadReaches100() throws InterruptedException {
        Counter counter = new Counter();
        CounterRunner.runThreads(1, 100, counter::increment);
        assertEquals(100, counter.getCount());
    }

    /** The lab requirement: 3 threads x 100 increments must give exactly 300. */
    @Test
    void threeThreadsReach300() throws InterruptedException {
        Counter counter = new Counter();
        CounterRunner.runThreads(3, 100, counter::increment);
        assertEquals(300, counter.getCount());
    }

    /** More contention: 10 threads x 100 increments give 1000. */
    @Test
    void tenThreadsReach1000() throws InterruptedException {
        Counter counter = new Counter();
        CounterRunner.runThreads(10, 100, counter::increment);
        assertEquals(1000, counter.getCount());
    }

    /** Repeat the 3-thread run many times so an occasional race would be caught. */
    @Test
    void resultIsStableAcrossRepeatedRuns() throws InterruptedException {
        for (int run = 0; run < 50; run++) {
            Counter counter = new Counter();
            CounterRunner.runThreads(3, 100, counter::increment);
            assertEquals(300, counter.getCount(), "failed on run " + run);
        }
    }
}
