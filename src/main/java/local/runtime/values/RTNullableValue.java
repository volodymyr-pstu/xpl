package local.runtime.values;

import local.core.type.NullableType;
import local.core.type.Type;

import java.util.Objects;

public class RTNullableValue extends RTValue {

    private final RTValue value;

    public RTNullableValue(RTValue value, Type type) {
        super(new NullableType(type));
        this.value = value;
    }

    public RTNullableValue() {
        this(null, null);
    }

    public RTValue getValue() {
        return value;
    }

    public RTValue copy() {
        return new RTNullableValue(value.copy(), type);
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

        if (!(obj instanceof RTNullableValue)) {
            return false;
        }

        return value.equals(((RTNullableValue) obj).getValue());
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

}
