package local.runtime.values;

import local.core.type.NullableType;
import local.core.type.Type;

public class RTNullableValue extends RTValue {

    private final RTValue value;

    public RTNullableValue(RTValue value, Type type) {
        super(new NullableType(type));
        this.value = value;
    }

    public RTValue getValue() {
        return value;
    }

    public RTValue copy() {
        return new RTNullableValue(value.copy(), type);
    }

    @Override
    public String toString() {
        return value.toString();
    }

}
