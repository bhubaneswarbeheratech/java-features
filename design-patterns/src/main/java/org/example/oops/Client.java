package org.example.oops;

public class Client {
    public static void main(String[] args) {
        PaymentService ps = new PaymentService();
        ps.addPaymentMethod("DebitCard",new DebitCard("1234","John Doe"));
        ps.addPaymentMethod("CreditCard",new CreditCard("5678","John Doe"));
        ps.addPaymentMethod("UPI",new UPI("JohnDoe27"));
        ps.addPaymentMethod("Wallet",new Wallet());
        ps.makePayment("JonDoeUPI");
        ps.makePayment("JohnDoeCard");
        ps.makePayment("JohnDoeWallet");

    }
}