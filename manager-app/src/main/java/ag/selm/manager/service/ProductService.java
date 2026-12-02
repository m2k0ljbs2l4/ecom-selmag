package ag.selm.manager.service;

import ag.selm.manager.entity.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {

    public List<Product> findAllProducts();
}
