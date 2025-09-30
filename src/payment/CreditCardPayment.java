package payment;

import paymentGateway.PaymentGateway;

public class CreditCardPayment extends Payment{
    @Override
    public void pay(double amount) {
        System.out.println("CreditCard payment initiated");
        getGateway().processPayment(amount);
    }

    public CreditCardPayment(PaymentGateway  paymentGateway) {
        super(paymentGateway);
    }
}
