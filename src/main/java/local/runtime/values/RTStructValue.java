package local.runtime.values;

import local.core.type.StructField;
import local.core.type.StructType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RTStructValue extends RTValue {

    private final List<StructField> fields;
    private Map<String, RTValue> fieldsAndValues = new HashMap<>();

    public RTStructValue(StructType structType) {
        super(structType);
        this.fields = structType.getFields();
    }

    public RTValue getValue(String name) {
        return fieldsAndValues.get(name);
    }

    public void setValue(String name, RTValue value) {
        fieldsAndValues.put(name, value);
    }

    @Override
    public RTValue copy() {
        final Map<String, RTValue> newFieldsAndValues = new HashMap<>();

        for (StructField field : fields) {
            newFieldsAndValues.put(field.getName(), fieldsAndValues.get(field.getName()).copy());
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

}
