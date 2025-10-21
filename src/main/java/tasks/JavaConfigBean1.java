package tasks;

import org.springframework.stereotype.Component;

public class JavaConfigBean1 {
    String message;

    JavaConfigBean1(String message) {
        this.message = message;
    }

    public void getVoice() {
        System.out.println("Hello from JavaConfigBean1: " + message);
    }
}
