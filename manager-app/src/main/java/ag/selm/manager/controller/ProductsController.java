package ag.selm.manager.controller;

import ag.selm.manager.client.BadRequestException;
import ag.selm.manager.client.ProductsRestClient;
import ag.selm.manager.controller.payload.NewProductPayload;
import ag.selm.manager.entity.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/catalogue/products")
public class ProductsController {

    private final ProductsRestClient productsRestClient;

    @GetMapping("/list")
    public String getProductsList(Model model, @RequestParam(value = "filter", required = false) String filter) {
        List<Product> products;
        if (filter != null && !filter.isEmpty()) {
            products = this.productsRestClient.findAllProducts(filter);
            model.addAttribute("filter", filter);
        } else {
            products = this.productsRestClient.findAllProducts();
        }
        model.addAttribute("products", products);
        return "catalogue/products/list";
    }

    @GetMapping("/create")
    public String getNewProductPage() {
        return "/catalogue/products/new_product";
    }

    @PostMapping("/create")
    public String createProduct(NewProductPayload payload,
                                Model model) {
        try {
            Product product = this.productsRestClient.createProduct(payload.title(), payload.details());
            return "redirect:/catalogue/products/%d".formatted(product.id());
        } catch (BadRequestException exception) {
            model.addAttribute("payload", payload);
            model.addAttribute("errors", exception.getErrors());
            return "/catalogue/products/new_product";
        }
    }

//    @GetMapping("/{productId:\\d+}")
//    public String getProduct(@PathVariable("productId") Integer productId, Model model) {
//        model.addAttribute("product", this.productService.findProduct(productId).orElseThrow());
//        return "/catalogue/products/product";
//    }
}
