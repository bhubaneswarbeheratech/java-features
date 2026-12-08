
package org.com.learning.java21.language;

/**
 * Demonstrates Unnamed Patterns and Variables (JEP 443 - Preview),
 * allowing unused variables to be represented using underscore.
 */
public class UnnamedPatternsExample {

    public static void main(String[] args) {

        try {
            Integer.parseInt("INVALID");
        } catch (NumberFormatException _) {
            System.out.println("Invalid number received");
        }
    }
}
