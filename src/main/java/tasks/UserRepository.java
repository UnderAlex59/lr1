package tasks;

import org.springframework.stereotype.Component;

@Component
public class UserRepository {

    public String getUser() {
        return "Petrov Andrey, 23 years";
    }
}
