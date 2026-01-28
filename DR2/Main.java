package DR2;

public class Main {

    public static void main(String[] args) {

        // DRY — DR2.Logger
        Logger logger = new Logger();
        logger.log("ERROR", "File not found");
        logger.log("WARNING", "Low memory");
        logger.log("INFO", "Application started");

        // KISS — DR2.NumberProcessor
        NumberProcessor processor = new NumberProcessor();
        processor.processNumbers(new int[]{-2, 0, 5, 10});

        // KISS — DR2.Calculator
        Calculator calculator = new Calculator();
        System.out.println(calculator.divide(10, 2)); // 5
        System.out.println(calculator.divide(10, 0)); // 0

        // YAGNI — DR2.User
        User user = new User("Ali", "ali@mail.com");

        // YAGNI — FileReader
        SimpleFileReader reader = new SimpleFileReader();
        System.out.println(reader.readFile("test.txt"));
    }
}
