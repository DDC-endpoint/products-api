package uk.ac.westminster.products_api.service;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<>();
    private Long nextID = 1L;

    public ProductService() {
        products.add(new DigitalProduct(nextID++, "Clean Code (E-book)", 29.99,"/downloads/clean-code.pdf", 4.2));
        products.add(new PhysicalProduct(nextID++, "27-inch Monitor", 249.99, 5.4, "61cm x 41cm x 18cm"));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(Long id){
        return products.stream()
                       .filter(p -> p.getId().equals(id))
                       .findFirst()
                       .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product addProduct(Product product) {
        product.setId(nextID++);
        products.add(product);
        return product;
    }

    public void deleteProduct(Long id){
        getProductById(id); // throws 404 if it is not there
        products.removeIf(p -> p.getId().equals(id));
    }

    public List<Product> findByName(String name){
        return products.stream()
                       .filter(p -> p.getName().contains(name))
                       .toList();
    }

    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : products) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }
}
