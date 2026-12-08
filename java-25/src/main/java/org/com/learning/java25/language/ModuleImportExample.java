package org.com.learning.java25.language;

import module java.base;

/**
 *
 * Learning: Import all exported packages of a module using one declaration.
 *
 */
public class ModuleImportExample {

    public static void main(String[] args) {
        List<String> payments =
                List.of("UPI", "NEFT", "RTGS");

        payments.forEach(System.out::println);
    }
}