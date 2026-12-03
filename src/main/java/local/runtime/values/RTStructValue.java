package local.runtime.values;

import local.core.type.StructField;
import local.core.type.StructType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RTStructValue extends RTValue {

    private final List<RTValue> values;
    private final List<StructField> fields;
    private final Map<String, Integer> fieldsIndexes = new HashMap<>();

    public RTStructValue(List<RTValue> values, List<StructField> fields) {
        super(new StructType(fields));
        this.values = values;
        this.fields = fields;
        for (int i = 0; i < fields.size(); i++) {
            final StructField field = fields.get(i);
            fieldsIndexes.put(field.getName(), i);
        }
    }

    public RTValue getValue(String name) {
        return values.get(fieldsIndexes.get(name));
    }

    public void setValue(String name, RTValue value) {
        values.set(fieldsIndexes.get(name), value);
    }

    @Override
    public RTValue copy() {
        final List<RTValue> newListValues = new ArrayList<>();

        for (RTValue value : values) {
            newListValues.add(value.copy());
        }

        return new RTStructValue(newListValues, fields);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ ");
        for (int i = 0; i < fields.size(); i++) {
            sb.append(fields.get(0).getName());
            sb.append(":");
            sb.append(values.get(i));
            if (i < fields.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(" }");
        return sb.toString();
    }

}
