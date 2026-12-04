package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import org.junit.jupiter.api.Test;

import task3.SharedListDemo;

/** JUnit 5 tests for Lab Task 3 (CopyOnWriteArrayList shared by threads). */
class Task3SharedListTest {

    /** Starts the given threads together and waits for all of them to finish. */
    private static void runAll(List<Thread> threads) throws InterruptedException {
        threads.forEach(Thread::start);
        for (Thread t : threads) {
            t.join();
        }
    }

    /** The list is empty before any thread runs. */
    @Test
    void listStartsEmpty() {
        assertTrue(new SharedListDemo().getList().isEmpty());
    }

    /** One writer: all its values are added in order. */
    @Test
    void singleWriterAddsAllValuesInOrder() throws InterruptedException {
        SharedListDemo demo = new SharedListDemo();
        runAll(List.of(new Thread(demo.writer(0, 100))));
        assertEquals(100, demo.getList().size());
        assertEquals(0, demo.getList().get(0));
        assertEquals(99, demo.getList().get(99));
    }

    /** 3 writers x 1000 items plus 2 readers running together: nothing is lost. */
    @Test
    void concurrentReadsAndWritesKeepAllElements() throws InterruptedException {
        SharedListDemo demo = new SharedListDemo();
        List<Thread> threads = new ArrayList<>();
        for (int w = 0; w < 3; w++) {
            threads.add(new Thread(demo.writer(w * 1000, 1000)));
        }
        for (int r = 0; r < 2; r++) {
            threads.add(new Thread(demo.reader(20)));
        }
        runAll(threads);
        assertEquals(3000, demo.getList().size());
    }

    /** Every written value was unique, so a set of the list has the same size. */
    @Test
    void noValuesLostOrDuplicated() throws InterruptedException {
        SharedListDemo demo = new SharedListDemo();
        List<Thread> writers = new ArrayList<>();
        for (int w = 0; w < 3; w++) {
            writers.add(new Thread(demo.writer(w * 1000, 1000)));
        }
        runAll(writers);
        assertEquals(3000, new HashSet<>(demo.getList()).size());
    }

    /** Readers iterating while writers modify the list must not throw any exception. */
    @Test
    void readersNeverThrowWhileWritersModify() throws InterruptedException {
        SharedListDemo demo = new SharedListDemo();
        AtomicBoolean failed = new AtomicBoolean(false);
        List<Thread> threads = new ArrayList<>();
        threads.add(new Thread(demo.writer(0, 2000)));
        for (int r = 0; r < 3; r++) {
            Runnable reader = demo.reader(50);
            threads.add(new Thread(() -> {
                try {
                    reader.run();
                } catch (Exception e) { // e.g. ConcurrentModificationException
                    failed.set(true);
                }
            }));
        }
        runAll(threads);
        assertFalse(failed.get());
    }
}
