
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.util.IdGenerator;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.Timer;
import java.util.TimerTask;

public class MultithreadingTest {

    // Shared counter to demonstrate synchronization.
    static class SharedCounter {

        private int count = 0;

        public synchronized void increment() {
            count++;
        }

        public synchronized int getCount() {
            return count;
        }
    }

    public static void main(String[] args) {

        System.out.println("========== MULTITHREADING TEST ==========");

        SharedCounter counter = new SharedCounter();

        // Thread-safe collection for generated IDs.
        Set<Integer> generatedIds =
                ConcurrentHashMap.newKeySet();

        // Create five worker threads.
        ExecutorService executor =
                Executors.newFixedThreadPool(5);

        System.out.println("\nStarting five worker threads...");

        for (int i = 1; i <= 5; i++) {

            final int threadNumber = i;

            executor.submit(() -> {

                System.out.println(
                        "Thread " + threadNumber + " started."
                );

                for (int j = 0; j < 1000; j++) {

                    // Synchronized counter update.
                    counter.increment();

                    // Atomic ID generation.
                    int id = IdGenerator.generateId();

                    generatedIds.add(id);
                }

                System.out.println(
                        "Thread " + threadNumber + " completed."
                );
            });
        }

        // Stop accepting new tasks.
        executor.shutdown();

        try {

            boolean completed = executor.awaitTermination(
                    30,
                    TimeUnit.SECONDS
            );

            if (!completed) {
                executor.shutdownNow();
                System.out.println("Threads did not finish in time.");
                return;
            }

            System.out.println("\n========== RESULTS ==========");

            System.out.println(
                    "Expected counter value: 5000"
            );

            System.out.println(
                    "Actual counter value: " + counter.getCount()
            );

            System.out.println(
                    "Expected generated IDs: 5000"
            );

            System.out.println(
                    "Unique generated IDs: " + generatedIds.size()
            );

            System.out.println(
                    "Synchronization: " +
                            (counter.getCount() == 5000
                                    ? "PASSED" : "FAILED")
            );

            System.out.println(
                    "AtomicInteger ID generation: " +
                            (generatedIds.size() == 5000
                                    ? "PASSED" : "FAILED")
            );

            // Demonstrate TimerTask.
            System.out.println(
                    "\n========== TIMERTASK TEST =========="
            );

            Timer timer = new Timer(true);

            TimerTask reminderTask = new TimerTask() {

                @Override
                public void run() {
                    System.out.println(
                            "MediTrack reminder: Scheduled task executed!"
                    );
                }
            };

            System.out.println(
                    "Scheduling reminder for 2 seconds..."
            );

            timer.schedule(reminderTask, 2000);

            Thread.sleep(2500);

            timer.cancel();

            System.out.println("\nMultithreading tests completed.");

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Multithreading test interrupted."
            );
        }
    }
}
