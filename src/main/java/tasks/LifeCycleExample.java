package tasks;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class LifeCycleExample {

    LifeCycleExample() {
        System.out.println("Вызвался конструктор LifeCycleExample " + this);
    }

    public void use() {
        System.out.println("Используем LifeCycleExample" + this);
    }

    @PostConstruct
    public void init() {
        System.out.println("Создание компонента LifeCycleExample прошло успешно: " + this);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Уничтожение бина LifeCycleExample: " + this);
    }
}
