public class ErrorLogProcessor extends LogProcessor {
    public ErrorLogProcessor(int level) {
        super(level);
    }

    @Override
    protected void write(String message) {
        System.out.println("Error::Logger: " + message);
    }
}
