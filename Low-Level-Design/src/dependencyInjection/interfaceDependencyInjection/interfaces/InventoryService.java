package dependencyInjection.interfaceDependencyInjection.interfaces;

public interface InventoryService {
    boolean isAvailable(String item);
    void reduceStock(String item);
}
