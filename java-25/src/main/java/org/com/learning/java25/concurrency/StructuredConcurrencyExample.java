package org.com.learning.java25.concurrency;

import java.util.concurrent.StructuredTaskScope;

/**
 * Learning: Manage related concurrent tasks as one unit.
 * This requires preview support in Java 25.
 *
 */
public class StructuredConcurrencyExample {

    public static void main(String[] args) throws Exception {

        try (var scope = StructuredTaskScope.open()) {

            var accountTask =
                    scope.fork(() -> "Account details");

            var balanceTask =
                    scope.fork(() -> "Account balance");

            scope.join();

            System.out.println(accountTask.get());
            System.out.println(balanceTask.get());
        }
    }
}