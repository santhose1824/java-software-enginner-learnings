package dependencyInjection.problem;

public class RazorPayPaymentService {
    public boolean pay(String user, double amount) {
        System.out.println("[RazorPay] " + user + " paid Rs." + amount);
        return true; // mocked
    }
}
