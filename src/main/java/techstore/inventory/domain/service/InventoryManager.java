package techstore.inventory.domain.service;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InventoryManager {
    private Map<String, Integer> products = new HashMap<>();
    private int totalProducts = 0;
    private static final Logger LOGGER = Logger.getLogger(InventoryManager.class.getName());

    public void addProduct(String productId, int quantity) {
        // 1) Si el producto ya existe, acumular cantidad; si no, crear entrada
        if (products.containsKey(productId)) {
            products.put(productId, products.get(productId) + quantity);
        } else {
            products.put(productId, quantity);
        }
        // 2) Actualizar el total de productos
        totalProducts += quantity;
    }

    public void removeProduct(String productId) {
        // 1) Si existe el producto, descontar su cantidad del total
        if (products.containsKey(productId)) {
            totalProducts -= products.get(productId);
            products.remove(productId);
        }
    }

    public void displayInventory() {
        // 1) Registrar en log el total acumulado
        LOGGER.log(Level.INFO, "Total products: {0}", totalProducts);
        // 2) Registrar en log cada elemento del inventario
        products.forEach((id, quantity) ->
                LOGGER.log(Level.INFO, "Product ID: {0}, Quantity: {1}", new Object[]{id, quantity}));
    }

    public void logSale(String productId, int quantity) {
        // 1) Verificar existencia y stock suficiente
        if (products.containsKey(productId) && products.get(productId) >= quantity) {
            // 2) Descontar la cantidad vendida y actualizar totales
            products.put(productId, products.get(productId) - quantity);
            totalProducts -= quantity;
            // 3) Registrar venta exitosa
            LOGGER.log(Level.INFO, "Sale logged: {0}, Quantity: {1}", new Object[]{productId, quantity});
        } else {
            // 4) Registrar error por falta de stock
            LOGGER.log(Level.WARNING, "Error: Not enough stock for product {0}", productId);
        }
    }
}

