package dependencyInjection.problem;

public class InventoryService {
    public boolean isAvailable(String item) {
        System.out.println("[Inventory] Checking stock for " + item);
        return true; // mocked
    }

    public void reduceStock(String item) {
        System.out.println("[Inventory] Reduced stock for " + item);
    }
}
