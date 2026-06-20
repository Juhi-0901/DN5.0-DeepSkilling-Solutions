public class TestSingleton {
    public static void main(String[] args) {
        
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();
        
        logger1.log("First message from logger1");
        logger2.log("Second message from logger2");
        
        System.out.println("logger1 == logger2 ? " + (logger1 == logger2));
        
        if (logger1 == logger2) {
            System.out.println("Singleton Pattern works! Only one instance exists.");
        } else {
            System.out.println("Something went wrong - two different instances exist.");
        }
    }
}