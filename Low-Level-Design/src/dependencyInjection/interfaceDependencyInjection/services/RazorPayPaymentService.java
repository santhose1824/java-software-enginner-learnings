package dependencyInjection.interfaceDependencyInjection.services;

import dependencyInjection.interfaceDependencyInjection.interfaces.PaymentService;

public class RazorPayPaymentService implements PaymentService {
    @Override
    public boolean pay(String user, double amount) {
        System.out.println("[RazorPay] " + user + " paid Rs." + amount);
        return true;
    }
}
