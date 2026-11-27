package adapter;

import java.util.UUID;

public class PaymentAdapter implements PaymentProcessor{
    public AnotherPaymentService service;

    public PaymentAdapter(AnotherPaymentService service){
        this.service = service;
    }

    @Override
    public void execute(double amount) {
        int amount1 = (int)(amount*100);
        service.executePayment(amount1);
    }
}
