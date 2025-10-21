package tasks;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TestHelloService {
    @Autowired
    HelloService task1;

    public void saySmth() {
        System.out.println(task1.sayHello());
    }
}
