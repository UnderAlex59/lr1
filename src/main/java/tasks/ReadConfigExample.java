package tasks;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ReadConfigExample {

    @Value("${database.username:unknown}")
    private String dbName;

    public void printName() {
        System.out.println(dbName);
    }
}
