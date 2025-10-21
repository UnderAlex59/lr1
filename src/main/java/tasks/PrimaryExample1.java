package tasks;

import org.springframework.stereotype.Component;

@Component
public class PrimaryExample1 implements PrimaryExample {
    @Override
    public void doSomething() {
        System.out.println("doSomething in PrimaryExample1");
    }
}
