package local.runtime.values;

import local.core.type.NumberType;

public class RTNumberValue extends RTValue {

    private final double value;

    public RTNumberValue(double value) {
        super(new NumberType());
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    public RTValue copy() {
        return new RTNumberValue(value);
    }

    @Override
    public String toString() {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof RTNumberValue)) {
            return false;
        }

        final RTNumberValue rtValue = (RTNumberValue) obj;

        return value == rtValue.value;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }

}
