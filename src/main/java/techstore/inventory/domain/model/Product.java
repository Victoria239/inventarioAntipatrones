package techstore.inventory.domain.model;

public class Product {
    private String id;
    private int quantity;

    public Product(String id, int quantity) {
        // 1) Inicializar el identificador único del producto
        this.id = id;
        // 2) Establecer la cantidad inicial disponible en inventario
        this.quantity = quantity;
    }

    public String getId() {
        // 1) Devolver el identificador del producto
        return id;
    }

    public int getQuantity() {
        // 1) Devolver la cantidad actual en inventario
        return quantity;
    }

    public void setQuantity(int quantity) {
        // 1) Actualizar la cantidad disponible en inventario
        this.quantity = quantity;
    }
}

