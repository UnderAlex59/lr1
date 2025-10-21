package tasks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MethodAutowired {

    @Autowired
    public void askAnything(MethodAutowiredDep methodAutowiredDep) {
        methodAutowiredDep.say();
    }
}
