package example.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyAppConfig {

    @Bean
    public MyDAO myDAO() {
        return new MyDAO();
    }

    @Bean
    public MyHelper myHelper() {
        return new MyHelper();
    }

    @Bean
    public MyLogger myLogger(MyHelper helper) {
        return new MyLogger(helper);
    }

    @Bean
    public MyService myService(MyDAO dao, MyLogger logger) {
        return new MyService(3.1415, 2.7182, "hi", dao, logger);
    }
}
