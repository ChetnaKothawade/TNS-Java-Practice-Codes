package tns;

public class MethodOveriding {
	
	public static void main(String[] args) {

        Payment p;

        // Using Credit Card
        p = new CreditCard();
        p.pay();

        // Using UPI
        p = new UPI();
        p.pay();
    }
}
