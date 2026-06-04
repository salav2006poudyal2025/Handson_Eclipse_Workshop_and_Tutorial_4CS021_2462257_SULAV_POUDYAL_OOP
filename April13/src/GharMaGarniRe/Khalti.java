package GharMaGarniRe;

interface PaymentMethod {
	void processPayment(double amount);
}

class Esewa implements PaymentMethod {
 @Override
 public void processPayment(double amount) {
     System.out.println("Processing payment of Rs. " + amount + " through eSewa.");
 }
}

public class Khalti implements PaymentMethod {
 @Override
 public void processPayment(double amount) {
     System.out.println("Processing payment of Rs. " + amount + " through Khalti.");
 }

public static void main(String[] args) {
     PaymentMethod esewaPayment = new Esewa();
     esewaPayment.processPayment(1500.00);

     PaymentMethod khaltiPayment = new Khalti();
     khaltiPayment.processPayment(2500.00);
 }
}
