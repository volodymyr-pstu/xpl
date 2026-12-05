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

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof RTBooleanValue)) {
            return false;
        }

        final RTBooleanValue rtValue = (RTBooleanValue) obj;

        return value == rtValue.value;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(value);
    }

}
