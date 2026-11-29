
package interfaces;

public interface InventoryOperations {

    void addStock(int productId, int quantity);

    void reduceStock(int productId, int quantity);

    void viewLowStock();

    void viewStockHistory();
}
