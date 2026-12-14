package dependencyInjection.interfaceDependencyInjection.interfaces;

// The client class implements this interface to say "inject an InventoryService into me"
public interface InventoryServiceInjector {
    void injectInventoryService(InventoryService inventoryService);
}
