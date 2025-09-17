import example.app.MyService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MyApplication {

    public static void main(String[] args) {

        ApplicationContext ctx =
                new ClassPathXmlApplicationContext("beans.xml");

        MyService service =
                ctx.getBean(MyService.class);

        System.out
                .println(service);
    }
}
