package local.runtime.values;

import local.core.type.ArrayType;
import local.core.type.Type;

import java.util.ArrayList;
import java.util.List;

public class RTArrayValue extends RTValue {

    private final List<RTValue> values;
    private final Type arrayType;

    public RTArrayValue(List<RTValue> values, Type arrayType) {
        super(new ArrayType(arrayType));
        this.values = values;
        this.arrayType = arrayType;
    }

    public RTValue getValue(int i) {
        return values.get(i);
    }

    public void setValue(int i, RTValue value) {
        values.add(i, value);
    }

    public RTValue copy() {
        final List<RTValue> newListValues = new ArrayList<>();

        for (RTValue value : values) {
            newListValues.add(value.copy());
        }

        return new RTArrayValue(newListValues, arrayType);
    }

}
