package ag.selm.customer.service;

import ag.selm.customer.entity.FavouriteProduct;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface FavouriteProductsService {

    Mono<FavouriteProduct> addProductToFavourites(Integer productId);

    Mono<Void> removeProductFromFavourites(Integer productId);

    Mono<FavouriteProduct> findFavouriteProductByProduct(Integer productId);

    Flux<FavouriteProduct> findFavouriteProducts();
}
