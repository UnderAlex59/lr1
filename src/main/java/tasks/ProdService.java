package tasks;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class ProdService implements AbstractService {

    @Override
    public void sayHello() {
        System.out.println("Prod Service say hello");
    }
}
