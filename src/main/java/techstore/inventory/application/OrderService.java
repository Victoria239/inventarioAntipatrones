package techstore.inventory.application;
import techstore.inventory.domain.model.Order;
import techstore.inventory.domain.service.InventoryService;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class OrderService {

    private final List<Order> orders = new ArrayList<>();
    private final InventoryService inventoryService;
    private final NotificationService notificationService;
    private static final Logger LOGGER = Logger.getLogger(OrderService.class.getName());

    public OrderService(InventoryService inventoryService, NotificationService notificationService) {
        this.inventoryService = inventoryService;
        this.notificationService = notificationService;
    }

    public void createOrder(String productId, int quantity, String email) {
        try {
            // 1) Validar y registrar la venta en el inventario (descuenta stock)
            inventoryService.registerSale(productId, quantity);
            // 2) Construir la orden con los datos proporcionados
            Order order = new Order(productId, quantity);
            // 3) Guardar la orden en la lista en memoria
            orders.add(order);

            // 4) Registrar en log la creación de la orden (defer construcción)
            LOGGER.log(Level.INFO, () -> "Orden creada: " + order);
            // 5) Enviar confirmación al cliente a través del servicio de notificaciones
            notificationService.sendOrderConfirmation(email, order.toString());
        } catch (IllegalArgumentException e) {
            // Producto no existe
            LOGGER.log(Level.WARNING, "Error al crear la orden: producto no encontrado ({0})", productId);
        } catch (IllegalStateException e) {
            // Stock insuficiente
            LOGGER.log(Level.WARNING, "Stock insuficiente para el producto {0} (cantidad solicitada: {1})",
                    new Object[]{productId, quantity});
        } catch (Exception e) {
            // Error inesperado
            LOGGER.log(Level.SEVERE, "Error inesperado al crear la orden", e);
        }
    }

    public void displayOrders() {
        // 1) Validar si hay órdenes para mostrar
        if (orders.isEmpty()) {
            LOGGER.info("No hay órdenes registradas.");
            return;
        }

        // 2) Iterar y registrar cada orden
        LOGGER.info("Listado de órdenes actuales:");
        for (Order order : orders) {
            LOGGER.log(Level.INFO, order::toString);
        }
    }

    public List<Order> getAllOrders() {
        // Retornar una copia inmutable de las órdenes para preservar encapsulamiento
        return new ArrayList<>(orders);
    }
}

