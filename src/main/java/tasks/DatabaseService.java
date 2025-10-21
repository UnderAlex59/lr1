package tasks;

import javax.xml.crypto.Data;

public class DatabaseService {

    String dbName;


    public DatabaseService(String dbName) {
        this.dbName = dbName;
        System.out.println("""
                Подключение к базе получено (заметим, что конструктор вызвался задолго до выполнения "бизнес логики")
                """);
    }

    public void printDbName() {
        System.out.println("Подключен к базе " + dbName);
    }
}
