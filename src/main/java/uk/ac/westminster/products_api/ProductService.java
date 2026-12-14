//TUT3 Activity:1 Task:2 - Create class, name, add @Service & import it
package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {


    //TUT7 Activity:4 Task:15 - add repo field and constructor
    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public void deleteProduct(Long id) {
        repository.delete(id);
    }



    //TUT3 Activity:1 Task:4 - write getAllProducts and addProduct
    //--> TUT7
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    //TUT3 Activity:3 Task:8 - Add getProductById
    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }

    // TUT3 Activity:5 Task:16 - business logic stays in service
    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }


    //TUT5 Activity:5 Task:17 - Add getAllSummeries()
    public List<String> getAllSummaries(){
        List<String> summaries = new ArrayList<>();
        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }

}
