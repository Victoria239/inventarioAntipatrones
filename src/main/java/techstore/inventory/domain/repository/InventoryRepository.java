package techstore.inventory.domain.repository;
import techstore.inventory.domain.model.Product;
import java.util.List;
import java.util.Optional;

public interface InventoryRepository {
    void save(Product product);
    void remove(String productId);
    Optional<Product> findById(String productId);
    List<Product> findAll();
}


