package adapter;

import adapter.AnotherPaymentService;
import adapter.PaymentAdapter;
import adapter.PaymentProcessor;

public class AdapterMain {
    public static void main(String[] args) {

        AnotherPaymentService externalService = new AnotherPaymentService();

        PaymentProcessor payment = new PaymentAdapter(externalService);

        payment.execute(1500.50);
        payment.execute(250.75);
    }
}
