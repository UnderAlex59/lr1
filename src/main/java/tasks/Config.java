package tasks;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@ComponentScan("tasks")
@PropertySource("classpath:application.properties")
@EnableCaching
@EnableAsync
public class Config {

    @Bean
    public static DatabaseService  getDatabaseService() {
        return new DatabaseService("Postgres");
    }

    @Bean
    public static JavaConfigBean1 getJavaConfigBean1() {
        return new JavaConfigBean1("Message from Config class");
    }

    @Bean
    public static JavaConfigBean2 getJavaConfigBean2() {
        return new JavaConfigBean2("Message from Config class");
    }

    @Bean
    public CacheManager cacheManager() {
        return new ConcurrentMapCacheManager("cacheableExampleRes");
    }
}