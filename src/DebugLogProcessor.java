public class DebugLogProcessor extends LogProcessor {
    public DebugLogProcessor(int level) {
        super(level);
    }

    @Override
    protected void write(String message) {
        System.out.println("File::Logger: " + message);
    }
}
