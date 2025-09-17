package example.app;

public class MyLogger {

    private final MyHelper helper;

    public MyLogger(MyHelper myHelper) {
        this.helper = myHelper;
    }

    public String log(String logData) {
        String helped = helper.help(2);
        return String.format("Logged %s and %s", logData, helped);
    }
}
