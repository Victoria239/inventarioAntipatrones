package techstore.inventory.domain.service;
import techstore.inventory.domain.model.Product;
import techstore.inventory.domain.repository.InventoryRepository;
import java.util.List;

// Servicio de dominio responsable de orquestar operaciones del inventario.
// Esta clase aplica las reglas de negocio sobre los productos utilizando
// el repositorio como abstracción de acceso a datos.
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        // 1) Recibir la dependencia del repositorio (inyección de dependencias)
        // 2) Guardar la referencia para usarla en las operaciones de negocio
        this.repository = repository;
    }

    public void addProduct(String id, int quantity) {
        // 1) Consultar si el producto ya existe
        var existing = repository.findById(id);
        if (existing.isPresent()) {
            // 2a) Si existe, sumar la cantidad y persistir
            Product product = existing.get();
            product.setQuantity(product.getQuantity() + quantity);
            repository.save(product);
        } else {
            // 2b) Si no existe, crear un nuevo producto y persistir
            repository.save(new Product(id, quantity));
        }
    }

    public void removeProduct(String id) {
        // 1) Buscar el producto y, si existe, eliminarlo por su id
        repository.findById(id).ifPresent(p -> repository.remove(id));
    }

    public void registerSale(String id, int quantity) {
        // 1) Verificar existencia del producto
        var optionalProduct = repository.findById(id);
        if (optionalProduct.isEmpty()) {
            throw new IllegalArgumentException("El producto no existe: " + id);
        }

        // 2) Validar stock suficiente
        Product product = optionalProduct.get();
        if (product.getQuantity() < quantity) {
            throw new IllegalStateException("Stock insuficiente para el producto: " + id);
        }

        // 3) Descontar la cantidad y persistir el nuevo estado
        product.setQuantity(product.getQuantity() - quantity);
        repository.save(product);
    }

    public List<Product> getAllProducts() {
        // 1) Obtener todos los productos del repositorio
        return repository.findAll();
    }

    public int getTotalQuantity() {
        // 1) Sumar la cantidad de cada producto para obtener el total
        return repository.findAll().stream()
                .mapToInt(Product::getQuantity)
                .sum();
    }
}

