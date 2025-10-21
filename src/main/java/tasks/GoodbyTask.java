package tasks;

import org.springframework.stereotype.Component;

@Component
public class GoodbyTask implements Task {
    @Override
    public void doTask() {
        System.out.println("Goodby Task");
    }
}
