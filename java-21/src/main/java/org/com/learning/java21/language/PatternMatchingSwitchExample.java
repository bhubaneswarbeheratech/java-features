
package org.com.learning.java21.language;

/**
 * Demonstrates Pattern Matching for switch (JEP 441), enabling
 * type-based branching with concise and readable syntax.
 */
public class PatternMatchingSwitchExample {

    static String process(Object value) {

        return switch (value) {
            case Integer amount ->
                    "Payment amount: " + amount;

            case String reference ->
                    "Payment reference: " + reference;

            case null ->
                    "No payment data";

            default ->
                    "Unknown payment type";
        };
    }

    public static void main(String[] args) {
        System.out.println(process(5000));
        System.out.println(process("TXN101"));
        System.out.println(process(null));
    }
}
