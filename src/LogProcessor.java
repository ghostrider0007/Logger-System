public abstract class LogProcessor {
    public static int INFO = 1;
    public static int DEBUG = 2;
    public static int ERROR = 3;

    protected int level;
    protected LogProcessor nextProcessor;

    public LogProcessor(int level) {
        this.level = level;
    }

    public void setNextProcessor(LogProcessor nextProcessor) {
        this.nextProcessor = nextProcessor;
    }

    // Handles the log if level matches, then passes to next
    public void log(int logLevel, String message) {
        if (logLevel >= this.level) {
            write(message);
        }
        if (nextProcessor != null) {
            nextProcessor.log(logLevel, message);
        }
    }

    protected abstract void write(String message);
}
