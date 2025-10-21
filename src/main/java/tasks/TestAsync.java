package tasks;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class TestAsync {

    @Async
    public void runTask1() throws InterruptedException {
        for (int i = 0; i < 20 ; i++) {
            System.out.println("Task 1 is running, step " + i);
            Thread.sleep(250);
        }
    }

    @Async
    public void runTask2() throws InterruptedException {
        for (int i = 0; i < 20 ; i++) {
            System.out.println("Task 2 is running, step " + i);
            Thread.sleep(250);
        }
    }
}
