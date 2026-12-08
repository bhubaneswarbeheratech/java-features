package org.com.learning.java25.concurrency;

/**
 *
 * Learning: Share immutable contextual data within a bounded execution scope,
 * instead of relying on mutable ThreadLocal state.
 */
public class ScopedValuesExample {

    private static final ScopedValue<String> USER =
            ScopedValue.newInstance();

    public static void main(String[] args) {

        ScopedValue.where(USER, "payment-service-user")
                .run(() -> processPayment());
    }

    private static void processPayment() {
        System.out.println("Current user: " + USER.get());

    }
}