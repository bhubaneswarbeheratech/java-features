package org.com.learning.java21.language;

/**
 * Demonstrates Record Patterns (JEP 440), allowing record
 * components to be extracted directly during pattern matching.
 */
record Payment(String reference, double amount) {}

public class RecordPatternsExample {

    public static void main(String[] args) {

        Object payment = new Payment("TXN101", 5000);

        if (payment instanceof Payment(String ref, double amount)) {
            System.out.println("Reference: " + ref);
            System.out.println("Amount: " + amount);
        }
    }
}
