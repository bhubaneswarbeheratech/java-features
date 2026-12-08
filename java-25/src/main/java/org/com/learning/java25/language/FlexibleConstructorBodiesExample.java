package org.com.learning.java25.language;

/**
 *
 * Learning: Validate constructor arguments before invoking the parent constructor.
 *
 */
class Payment {
    private final double amount;

    Payment(double amount) {
        this.amount = amount;
    }
}

class UpiPayment extends Payment {

    UpiPayment(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be positive"
            );
        }

        super(amount);
    }
}

public class FlexibleConstructorBodiesExample {

    void main() {
        UpiPayment payment = new UpiPayment(500);
        System.out.println("Payment created successfully");
    }
}
