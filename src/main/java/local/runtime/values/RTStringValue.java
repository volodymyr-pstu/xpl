package local.runtime.values;

import local.core.type.StringType;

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

}
