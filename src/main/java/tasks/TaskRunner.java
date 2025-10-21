package tasks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TaskRunner {
    List<Task> tasks;

    @Autowired
    TaskRunner(List<Task> tasks) {
        this.tasks = tasks;
    }

    public void runTasks() {
        for (Task task : tasks) {
            task.doTask();
        }
    }
}
