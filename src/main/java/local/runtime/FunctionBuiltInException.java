package local.runtime;

public class FunctionBuiltInException extends RuntimeException {

    public FunctionBuiltInException(String functionName, String message) {
        super("function '" + functionName + "': " + message);
    }

}
