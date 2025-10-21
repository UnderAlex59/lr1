package tasks;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

@Component
public class CacheableExample {
    @Cacheable(value = "cacheableExampleRes")
    public int getResult() throws InterruptedException {
        int res = 0;
        System.out.println("Выполняю сложную работу 100 минут");
        for (int i = 0; i < 10; i++) {
            res = res + i * 25;
            System.out.println("res = " + res);
            Thread.sleep(250);
        }
        return res;
    }
}