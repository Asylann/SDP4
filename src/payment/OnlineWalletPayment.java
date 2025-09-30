package payment;

import paymentGateway.PaymentGateway;

public class OnlineWalletPayment extends Payment{
    public OnlineWalletPayment(PaymentGateway gateway) {
        super(gateway);
    }

    @Override
    public void pay(double amount) {
        System.out.println("Online Wallet payment initiated");
        getGateway().processPayment(amount);
    }
}
