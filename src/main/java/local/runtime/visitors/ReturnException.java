package local.runtime.visitors;

import local.runtime.values.RTValue;

public class ReturnException extends RuntimeException {

    private RTValue value;

    public ReturnException(RTValue value) {
        this.value = value;
    }

    public RTValue getValue() {
        return value;
    }

}
