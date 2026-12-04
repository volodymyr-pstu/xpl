package local.runtime;

public class FunctionBuiltInException extends RuntimeException {

    public FunctionBuiltInException(String functionName, String message) {
        super("Built-in function '" + functionName + "':" + message);
    }

}
