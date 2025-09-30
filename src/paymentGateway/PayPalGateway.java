package paymentGateway;

public class PayPalGateway implements PaymentGateway{
    @Override
    public void processPayment(double amount) {
        System.out.printf("Processing payment %s$ with paypal ...\n",amount);
    }
}
