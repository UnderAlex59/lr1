package tasks;

import org.springframework.stereotype.Component;

@Component
public class MethodAutowiredDep {
    public void say() {
        System.out.println("Hello from MethodAutowiredDep");
    }
}
