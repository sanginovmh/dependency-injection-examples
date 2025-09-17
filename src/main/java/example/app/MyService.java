package example.app;

public class MyService {

    private final double someDouble;
    private final double otherDouble;
    private final String someString;

    private final MyDAO myDAO;
    private final MyLogger myLogger;

    public MyService(double someDouble, double otherDouble, String someString, MyDAO myDAO, MyLogger myLogger) {
        this.someDouble = someDouble;
        this.otherDouble = otherDouble;
        this.someString = someString;
        this.myDAO = myDAO;
        this.myLogger = myLogger;
    }

    @Override
    public String toString() {
        return "MyService{" +
                "someDouble=" + someDouble +
                ", otherDouble=" + otherDouble +
                ", someString='" + someString + '\'' +
                ", myDAO=" + myDAO.retrieveSomething() +
                ", myLogger=" + myLogger.log(someString) +
                '}';
    }
}
