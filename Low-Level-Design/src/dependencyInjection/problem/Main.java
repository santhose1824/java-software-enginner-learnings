package dependencyInjection.problem;

public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        orderService.orderFood("Santhose", "Biryani", 250.0);
    }
}
