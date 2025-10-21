package tasks;

import org.springframework.stereotype.Component;

@Component
public class HelloTask implements Task {
    @Override
    public void doTask() {
        System.out.println("Hello task");
    }
}
