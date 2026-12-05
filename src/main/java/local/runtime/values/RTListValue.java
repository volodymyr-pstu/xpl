package local.runtime.values;

import local.core.type.ListType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class RTListValue extends RTValue {

    private List<RTValue> values;

    public RTListValue(ListType type) {
        super(type);
        this.values = new ArrayList<>();
    }

    public RTValue getValue(int i) {
        return values.get(i);
    }

    public void setValue(int i, RTValue value) {
        if (i < values.size()) {
            values.set(i, value);
        }
    }

    public void addValue(RTValue value) {
        values.add(value);
    }

    public int getSize() {
        return values.size();
    }

    public RTValue copy() {
        final List<RTValue> newListValues = new ArrayList<>();

        for (RTValue value : values) {
            newListValues.add(value.copy());
        }

        final RTListValue value = new RTListValue((ListType) type);
        value.values = newListValues;

        return value;
    }

    @Override
    public String toString() {
        return Arrays.deepToString(values.toArray());
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof RTListValue)) {
            return false;
        }

        final RTListValue rtValue = (RTListValue) obj;

        return values.equals(rtValue.values);
    }

    @Override
    public int hashCode() {
        return Objects.hash(values);
    }

}
