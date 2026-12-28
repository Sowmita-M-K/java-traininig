class Payment {
    void pay(String mode,double amount){
        System.out.println("Paying:"+ amount+"via"+mode);
    }
}
class UpiPayment extends Payment{
    @Override
    void pay(String mode,double amount){
        System.out.println("Zero-fee=UPI" +amount+", "+mode);
    }
}
public class Main{
    public static void main(String args[]){
        Payment p= new UpiPayment(); // dynamic hashing
        p.pay("GPAY",1200.50);
    }
}
