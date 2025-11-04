package techstore.inventory.domain.repository;
import techstore.inventory.domain.model.Product;
import java.util.*;

// Implementación en memoria del repositorio de inventario.
// Almacena productos en un mapa para operaciones rápidas durante la ejecución.
public class InMemoryInventoryRepository implements InventoryRepository {
    private final Map<String, Product> products = new HashMap<>();

    @Override
    public void save(Product product) {
        // 1) Insertar o reemplazar el producto por su id
        products.put(product.getId(), product);
    }

    @Override
    public void remove(String productId) {
        // 1) Eliminar la entrada asociada a su id si existe
        products.remove(productId);
    }

    @Override
    public Optional<Product> findById(String productId) {
        // 1) Buscar el producto por su id y devolver Optional
        return Optional.ofNullable(products.get(productId));
    }

    @Override
    public List<Product> findAll() {
        // 1) Devolver una copia de los valores para evitar modificaciones externas
        return new ArrayList<>(products.values());
    }
}

