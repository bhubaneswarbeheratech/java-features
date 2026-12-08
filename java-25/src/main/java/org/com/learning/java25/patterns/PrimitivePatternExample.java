package org.com.learning.java25.patterns;

/**
 * Learning: Primitive type patterns in instanceof (preview feature).
 *
 */
public class PrimitivePatternExample {

    public static void main(String[] args) {

        Object value = Integer.valueOf(100);

        if (value instanceof int amount) {
            System.out.println("Amount: " + amount);
        }
    }
}