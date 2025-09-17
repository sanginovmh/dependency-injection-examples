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
        MyLogger logger = new MyLogger();
        logger.setHelper(helper);
        return logger;
    }

    @Bean
    public MyService myService(MyDAO dao, MyLogger logger) {
        MyService service = new MyService();
        service.setSomeDouble(3.1415);
        service.setOtherDouble(2.7182);
        service.setSomeString("hi");
        service.setMyDAO(dao);
        service.setMyLogger(logger);
        return service;
    }
}
