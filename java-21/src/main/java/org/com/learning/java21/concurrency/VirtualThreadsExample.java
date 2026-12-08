package org.com.learning.java21.concurrency;

import java.util.concurrent.Executors;

/**
 * Demonstrates Virtual Threads (JEP 444), lightweight JVM-managed
 * threads designed for highly concurrent I/O-bound applications.
 */
public class VirtualThreadsExample {

    public static void main(String[] args) {

        try (var executor =
                     Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 1; i <= 5; i++) {

                int paymentId = i;

                executor.submit(() ->
                        System.out.println(
                                "Processing payment: " + paymentId
                        )
                );
            }
        }
    }
}
