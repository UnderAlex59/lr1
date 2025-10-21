package tasks;

import org.springframework.stereotype.Component;

public class MyClass {
    String message;
    public void getVoice() {
        System.out.printf("I say: %s%n", message);
    }


}