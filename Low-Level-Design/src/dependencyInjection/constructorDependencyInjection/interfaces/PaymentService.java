package dependencyInjection.constructorDependencyInjection.interfaces;

public interface PaymentService {
    boolean pay(String user, double amount);
}
