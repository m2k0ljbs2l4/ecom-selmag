package ag.selm.feedback.repository;

import ag.selm.feedback.entity.FavouriteProduct;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface FavouriteProductRepository {
    Mono<FavouriteProduct> save(FavouriteProduct favouriteProduct);

    Mono<Void> deleteByProductId(Integer productId);

    Mono<FavouriteProduct> findByProductId(Integer productId);

    Flux<FavouriteProduct> findAll();
}
