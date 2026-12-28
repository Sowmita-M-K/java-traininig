// Abstract parent class
abstract class Payment {

    // Instance variables
    String paymentMode;
    double amount;

    // Constructor
    Payment(String paymentMode, double amount) {
        this.paymentMode = paymentMode;
        this.amount = amount;
    }

    // Abstract method
    abstract void makePayment();
}

// Child class 1
class UPI extends Payment {

    UPI(double amount) {
        super("UPI", amount);
    }

    @Override
    void makePayment() {
        System.out.println("Processing " + paymentMode);
        System.out.println("Using Google Pay");
        System.out.println("Payment amount: " + amount);
        System.out.println("UPI payment successful!");
    }
}

// Child class 2
class CreditCard extends Payment {

    CreditCard(double amount) {
        super("Credit Card", amount);
    }

    @Override
    void makePayment() {
        System.out.println("Processing " + paymentMode);
        System.out.println("Verifying card details");
        System.out.println("Payment amount: " + amount);
        System.out.println("Credit Card payment successful!");
    }
}

// Child class 3
class NetBanking extends Payment {

    NetBanking(double amount) {
        super("Net Banking", amount);
    }

    @Override
    void makePayment() {
        System.out.println("Processing " + paymentMode);
        System.out.println("Connecting to bank server");
        System.out.println("Payment amount: " + amount);
        System.out.println("Net Banking payment successful!");
    }
}

// Main class
public class Main {
    public static void main(String args[]) {

        Payment p1 = new UPI(1200);
        Payment p2 = new CreditCard(2500);
        Payment p3 = new NetBanking(5000);

        p1.makePayment();

        System.out.println();

        p2.makePayment();

        System.out.println();

        p3.makePayment();
    }
}