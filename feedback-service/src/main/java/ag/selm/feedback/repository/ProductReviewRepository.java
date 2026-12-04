package ag.selm.feedback.repository;

import ag.selm.feedback.entity.ProductReview;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface ProductReviewRepository extends ReactiveMongoRepository<ProductReview, UUID> {

    @Query("{'productId': ?0}")
    Flux<ProductReview> findAllByProductId(Integer productId);
}
