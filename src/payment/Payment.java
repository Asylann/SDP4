package payment;

import paymentGateway.PaymentGateway;

public abstract class Payment {
    private final PaymentGateway paymentGateway;

    public Payment(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    protected PaymentGateway getGateway() {
        return paymentGateway;
    }

    public abstract void pay(double amount);
}
