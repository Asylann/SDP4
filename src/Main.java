import payment.CreditCardPayment;
import payment.OnlineWalletPayment;
import payment.Payment;
import paymentGateway.PayPalGateway;
import paymentGateway.VisaGateway;

public class Main {
    public static void main(String[] args) {
        Payment ccPaypal = new CreditCardPayment(new PayPalGateway());
        ccPaypal.pay(120.5);

        Payment walletPaypal = new OnlineWalletPayment(new PayPalGateway());
        walletPaypal.pay(45);

        Payment ccVisa = new CreditCardPayment(new VisaGateway());
        ccVisa.pay(85.75);

        Payment kaspiVisa = new OnlineWalletPayment(new VisaGateway());
        kaspiVisa.pay(67);
    }
}
