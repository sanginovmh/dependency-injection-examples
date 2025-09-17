import example.app.MyAppConfig;
import example.app.MyService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MyApplication {

    public static void main(String[] args) {

        ApplicationContext ctx =
                new AnnotationConfigApplicationContext(MyAppConfig.class);

        MyService service =
                ctx.getBean(MyService.class);

        System.out
                .println(service);
    }
}
