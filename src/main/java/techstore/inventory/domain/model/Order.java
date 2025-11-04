package techstore.inventory.domain.model;
import java.time.LocalDateTime;

public class Order {
    private String productId;
    private int quantity;
    private LocalDateTime dateTime;

    public Order(String productId, int quantity) {
        // 1) Asignar el identificador del producto asociado a la orden
        this.productId = productId;
        // 2) Establecer la cantidad solicitada para la orden
        this.quantity = quantity;
        // 3) Registrar el momento de creación de la orden
        this.dateTime = LocalDateTime.now();
    }

    public String getProductId() {
        // 1) Devolver id del producto de la orden
        return productId;
    }

    public int getQuantity() {
        // 1) Devolver la cantidad solicitada
        return quantity;
    }

    public LocalDateTime getDateTime() {
        // 1) Devolver la fecha y hora de creación de la orden
        return dateTime;
    }

    @Override
    public String toString() {
        // 1) Representar la orden en un formato legible para logs/visualización
        return "Order{productId='" + productId + "', quantity=" + quantity + ", dateTime=" + dateTime + "}";
    }
}

