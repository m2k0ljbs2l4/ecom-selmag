package ag.selm.feedback.service;

import ag.selm.feedback.entity.FavouriteProduct;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface FavouriteProductsService {

    Mono<FavouriteProduct> addProductToFavourites(Integer productId, String userId);

    Mono<Void> removeProductFromFavourites(Integer productId, String userId);

    Mono<FavouriteProduct> findFavouriteProductByProduct(Integer productId, String userId);

    Flux<FavouriteProduct> findFavouriteProducts(String userId);
}
