package tasks;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class DbPrototype {

    DbPrototype() {
        System.out.println("Я новый экземпляр DbPrototype: " + this);
    }
}
