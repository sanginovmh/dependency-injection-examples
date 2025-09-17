package example.app;

public class MyService {

    private double someDouble;
    private double otherDouble;
    private String someString;

    private MyDAO myDAO;
    private MyLogger myLogger;

    public void setSomeDouble(double someDouble) {
        this.someDouble = someDouble;
    }

    public void setOtherDouble(double otherDouble) {
        this.otherDouble = otherDouble;
    }

    public void setSomeString(String someString) {
        this.someString = someString;
    }

    public void setMyDAO(MyDAO myDAO) {
        this.myDAO = myDAO;
    }

    public void setMyLogger(MyLogger myLogger) {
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
