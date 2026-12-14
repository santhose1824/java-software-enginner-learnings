package dependencyInjection.constructorDependencyInjection.services;

import dependencyInjection.constructorDependencyInjection.interfaces.InventoryService;

public class MockInventoryService implements InventoryService {
    @Override
    public boolean isAvailable(String item) {
        System.out.println("[Inventory] Checking stock for " + item);
        return true;
    }

    @Override
    public void reduceStock(String item) {
        System.out.println("[Inventory] Reduced stock for " + item);
    }
}
