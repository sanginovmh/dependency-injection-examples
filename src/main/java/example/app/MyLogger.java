package example.app;

public class MyLogger {

    private MyHelper helper;

    public void setHelper(MyHelper helper) {
        this.helper = helper;
    }

    public String log(String logData) {
        String helped = helper.help(2);
        return String.format("Logged %s and %s", logData, helped);
    }
}
