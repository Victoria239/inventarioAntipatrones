package techstore.inventory.ui;
import techstore.inventory.domain.model.Product;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConsoleUI {
    private static final Logger LOGGER = Logger.getLogger(ConsoleUI.class.getName());

    public void displayInventory(List<Product> products, int totalQuantity) {
        // 1) Mostrar encabezado de inventario
        LOGGER.info("Inventario actual:");
        // 2) Iterar y mostrar cada producto con su cantidad
        products.forEach(p ->
                LOGGER.log(Level.INFO, "Producto: {0} | Cantidad: {1}", new Object[]{p.getId(), p.getQuantity()}));
        // 3) Mostrar el total acumulado de unidades
        LOGGER.log(Level.INFO, "Total de productos: {0}", totalQuantity);
    }

    public void displayMessage(String message) {
        // 1) Mostrar un mensaje informativo genérico
        LOGGER.info(message);
    }
}



