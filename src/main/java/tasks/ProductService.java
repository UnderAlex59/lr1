package tasks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public void printProduct() {
        System.out.println(productRepository.getProduct());
    }
}
