package tasks;

import org.springframework.stereotype.Component;

@Component
public class ProductRepository {
    public String getProduct() {
        return "Банан";
    }
}
