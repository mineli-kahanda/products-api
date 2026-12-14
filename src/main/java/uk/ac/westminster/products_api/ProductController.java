package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    // TUT3 Activity 2 Task 5 - Autowire the service
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // TUT3 Activity 2 Task 7 - GET /products
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // TUT3 Activity 3 Task 9 - GET /products/{id}
    @GetMapping("/products/{id}")
    public Product getById(@PathVariable Long id) {
        return productService.getProductById(id).orElse(null);
    }

    // TUT5 Activity 3 Task 11 -
    // temporary fix: Jackson cannot build an abstract Product from JSON, so we use a concrete subclass.
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }

    // TUT3 Activity 4 Task 14 - DELETE /products/{id}
    @DeleteMapping("/products/{id}")
    public String deleteProductById(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Delete endpoint executed: ID: " + id + " product has been deleted successfully";
    }

    // TUT3 Activity 5 Task 17 - GET /products/search
    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    // TUT5 Activity 5 Task 18 - GET /products/summaries
    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }

}