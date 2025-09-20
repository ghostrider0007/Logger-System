public class InfoLogProcessor extends LogProcessor {
    public InfoLogProcessor(int level) {
        super(level);
    }

    @Override
    protected void write(String message) {
        System.out.println("Console::Logger: " + message);
    }
}