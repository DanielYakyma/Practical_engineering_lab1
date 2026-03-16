package algebraforge.engineering1.util;

public abstract class ProcessorData {
    public final String message;

    public ProcessorData(String message) {
        this.message = message;
    }

    public abstract int process(String input);
}
