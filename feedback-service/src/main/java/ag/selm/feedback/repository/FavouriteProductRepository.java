package ag.selm.feedback.repository;

import ag.selm.feedback.entity.FavouriteProduct;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface FavouriteProductRepository extends ReactiveMongoRepository<FavouriteProduct, UUID> {
    Mono<Void> deleteByProductId(Integer productId);

    Mono<FavouriteProduct> findByProductId(Integer productId);

    Flux<FavouriteProduct> findAllByUserId(String userId);

    Mono<Void> deleteByProductIdAndUserId(Integer productId, String userId);

    Mono<FavouriteProduct> findByProductIdAndUserId(Integer productId, String userId);
}
