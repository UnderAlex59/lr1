package tasks;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Primary
public class PrimaryExample2 implements PrimaryExample{
    @Override
    public void doSomething() {
        System.out.println("doSomething in PrimaryExample2");
    }
}
