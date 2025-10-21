package tasks;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevService implements AbstractService {
    @Override
    public void sayHello() {
        System.out.println("Dev Service say hello");
    }
}
