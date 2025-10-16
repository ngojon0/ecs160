package hwdp;

public class BadOperationException extends Exception {
    // TODO HWDP P2
    public BadOperationException(String methodName) {
        super("BadOperationException - Can't use " + methodName + " in this state.");
    }
}
