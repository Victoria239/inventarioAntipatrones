package techstore.inventory.application;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class OrderManager {
    private List<String> orders = new ArrayList<>();
    private static final Logger LOGGER = Logger.getLogger(OrderManager.class.getName());

    public void createOrder(String productId, int quantity) {
        // 1) Construir la cadena representando la orden
        String order = "Product ID: " + productId + ", Quantity: " + quantity;
        // 2) Agregar la orden a la lista en memoria
        orders.add(order);
        // 3) Registrar en log la creación de la orden
        LOGGER.log(Level.INFO, "Order created: {0}, Quantity: {1}", new Object[]{productId, quantity});
    }

    public void displayOrders() {
        // 1) Registrar cabecera
        LOGGER.info("Current Orders:");
        // 2) Iterar y registrar cada orden
        orders.forEach(LOGGER::info);
    }
}

