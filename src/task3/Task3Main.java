package task3;

import java.util.ArrayList;
import java.util.List;

/**
 * Lab Task 3: Concurrent Data Structures.
 * 3 writer threads + 2 reader threads access one CopyOnWriteArrayList at the same time.
 */
public class Task3Main {

    public static void main(String[] args) throws InterruptedException {
        SharedListDemo demo = new SharedListDemo();
        List<Thread> threads = new ArrayList<>();

        // Three writers, each adds 1000 unique numbers
        for (int w = 0; w < 3; w++) {
            threads.add(new Thread(demo.writer(w * 1000, 1000), "Writer-" + w));
        }
        // Two readers that keep reading while writing happens
        for (int r = 0; r < 2; r++) {
            threads.add(new Thread(demo.reader(50), "Reader-" + r));
        }

        threads.forEach(Thread::start);
        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Final list size (expected 3000): " + demo.getList().size());
    }
}
