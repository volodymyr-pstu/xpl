package local.runtime.values;

import local.core.type.ListType;
import local.core.type.Type;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RTListValue extends RTValue {

    private final List<RTValue> values;
    private final Type listType;

    public RTListValue(List<RTValue> values, Type listType) {
        super(new ListType(listType));
        this.values = values;
        this.listType = listType;
    }

    public RTValue getValue(int i) {
        return values.get(i);
    }

    public void setValue(int i, RTValue value) {
        values.set(i, value);
    }

    public RTValue copy() {
        final List<RTValue> newListValues = new ArrayList<>();

        for (RTValue value : values) {
            newListValues.add(value.copy());
        }

        return new RTListValue(newListValues, listType);
    }

    @Override
    public String toString() {
        return Arrays.deepToString(values.toArray());
    }

}
