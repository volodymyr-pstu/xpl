package local.runtime.values;

import local.core.type.BooleanType;

public class RTBooleanValue extends RTValue {

    private final boolean value;

    public RTBooleanValue(boolean value) {
        super(new BooleanType());
        this.value = value;
    }

    public boolean getValue() {
        return value;
    }

    public RTValue copy() {
        return new RTBooleanValue(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
