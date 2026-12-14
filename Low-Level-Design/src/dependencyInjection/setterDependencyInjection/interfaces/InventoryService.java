package dependencyInjection.setterDependencyInjection.interfaces;

public interface InventoryService {
    boolean isAvailable(String item);
    void reduceStock(String item);
}
