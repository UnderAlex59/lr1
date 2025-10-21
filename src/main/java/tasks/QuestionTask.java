package tasks;

import org.springframework.stereotype.Component;

@Component
public class QuestionTask implements Task {
    @Override
    public void doTask() {
        System.out.println("How are ypu?");
    }
}
