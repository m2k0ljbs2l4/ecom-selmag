package ag.selm.customer.client;

import ag.selm.customer.entity.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductsWebClient {
    Flux<Product> findAllProducts(String filter);

    Mono<Product> findProduct(Integer id);
}
