package ag.selm.manager.client;

import ag.selm.manager.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductsRestClient {
    public List<Product> findAllProducts();

    public List<Product> findAllProducts(String filter);

    Product createProduct(String title, String details);

    Optional<Product> findProduct(Integer productId);

    void updateProduct(Integer id, String title, String details);

    void deleteProduct(Integer id);
}
