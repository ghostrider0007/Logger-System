//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LogProcessor errorLogger = new ErrorLogProcessor(LogProcessor.ERROR);
        LogProcessor debugLogger = new DebugLogProcessor(LogProcessor.DEBUG);
        LogProcessor infoLogger = new InfoLogProcessor(LogProcessor.INFO);

        // Build chain: Error -> Debug -> Info
        errorLogger.setNextProcessor(debugLogger);
        debugLogger.setNextProcessor(infoLogger);

        // Logging messages
        System.out.println("---- Log INFO ----");
        errorLogger.log(LogProcessor.INFO, "This is an info message");

        System.out.println("---- Log DEBUG ----");
        errorLogger.log(LogProcessor.DEBUG, "This is a debug message");

        System.out.println("---- Log ERROR ----");
        errorLogger.log(LogProcessor.ERROR, "This is an error message");
    }
}