package local.runtime.values;

import local.core.type.StructField;
import local.core.type.StructType;

import java.util.*;

public class RTStructValue extends RTValue {

    private final List<StructField> fields;
    private final Set<String> fieldNames;
    private Map<String, RTValue> fieldsAndValues = new HashMap<>();

    public RTStructValue(StructType structType) {
        super(structType);
        this.fields = structType.getFields();
        this.fieldNames = new HashSet<>();
        for (StructField field : fields) {
            fieldNames.add(field.getName());
        }
    }

    public RTValue getValue(String name) {
        return fieldsAndValues.get(name);
    }

    public void setValue(String name, RTValue value) {
        fieldsAndValues.put(name, value);
    }

    public boolean hasField(String fieldName) {
        return fieldNames.contains(fieldName);
    }

    @Override
    public RTValue copy() {
        final Map<String, RTValue> newFieldsAndValues = new HashMap<>();

        for (StructField field : fields) {
            if (fieldsAndValues.containsKey(field.getName())) {
                newFieldsAndValues.put(field.getName(), fieldsAndValues.get(field.getName()).copy());
            }
        }

        RTStructValue newStructure = new RTStructValue((StructType) type);
        newStructure.fieldsAndValues = newFieldsAndValues;
        return newStructure;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ ");
        for (int i = 0; i < fields.size(); i++) {
            String fieldName = fields.get(i).getName();
            sb.append(fieldName);
            sb.append(": ");
            RTValue value = fieldsAndValues.get(fieldName);
            sb.append(value != null ? value : "UNINITIALIZED");
            if (i < fields.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(" }");
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof RTStructValue)) {
            return false;
        }

        final RTStructValue rtValue = (RTStructValue) obj;

        List<RTValue> values = new ArrayList<>();

        for (StructField field : fields) {
            values.add(fieldsAndValues.get(field.getName()));
        }

        List<RTValue> rtValues = new ArrayList<>();

        for (StructField field : rtValue.fields) {
            rtValues.add(rtValue.fieldsAndValues.get(field.getName()));
        }

        return ((fields.equals(rtValue.fields)) && (values.equals(rtValues)));
    }

    @Override
    public int hashCode() {
        List<RTValue> values = new ArrayList<>();

        for (StructField field : fields) {
            values.add(fieldsAndValues.get(field.getName()));
        }

        return Objects.hash(fields, values);
    }

}
