/**
 *
 * Learning: Write small
 * Java programs without explicitly declaring a class or static main method.
 */

void main() {
    System.out.println("Hello Java 25!");

    var payments = java.util.List.of(
            "UPI", "NEFT", "RTGS"
    );

    payments.forEach(System.out::println);
}