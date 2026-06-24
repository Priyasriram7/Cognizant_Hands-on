
public class AdapterTest {

    public static void main(String[] args) {

        PaymentProcessor payment;

        payment = new PayPalAdapter();

        payment.processPayment(5000);

        payment = new StripeAdapter();

        payment.processPayment(2500);

        payment = new RazorpayAdapter();

        payment.processPayment(1000);

    }

}
