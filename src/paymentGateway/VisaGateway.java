package paymentGateway;

public class VisaGateway implements PaymentGateway{

    @Override
    public void processPayment(double amount) {
        System.out.printf("Processing payment %s$ with visa ...\n",amount);
    }
}
