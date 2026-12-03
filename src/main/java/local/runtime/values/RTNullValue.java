package local.runtime.values;

import local.core.type.NullableType;

public class RTNullValue extends RTValue {

    public RTNullValue() {
        super(new NullableType(null));
    }

    public RTValue copy() {
        return new RTNullValue();
    }

    @Override
    public String toString() {
        return "null";
    }

}
