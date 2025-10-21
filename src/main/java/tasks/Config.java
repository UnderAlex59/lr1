package tasks;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("tasks")
@PropertySource("classpath:application.properties")
public class Config {

    @Bean
    public static DatabaseService  getDatabaseService() {
        return new DatabaseService("Postgres");
    }


}