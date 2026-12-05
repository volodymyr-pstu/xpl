package local.runtime.values;

import local.core.type.StringType;

import java.util.Objects;

public class RTStringValue extends RTValue {

    private final String value;

    public RTStringValue(String value) {
        super(new StringType());
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public RTValue copy() {
        return new RTStringValue(value);
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof RTStringValue)) {
            return false;
        }

        final RTStringValue rtValue = (RTStringValue) obj;

        return value.equals(rtValue.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

}
