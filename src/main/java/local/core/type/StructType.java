package local.core.type;

import java.util.*;

public class StructType extends Type {

    private final List<StructField> fields;
    private final Map<String, StructField> fieldsName = new HashMap<>();

    public StructType(List<StructField> fields) {
        super(TypeId.STRUCT);
        this.fields = fields;
        for (StructField field : fields) {
            fieldsName.put(field.getName(), field);
        }
    }

    public StructType() {
        this(new ArrayList<>());
    }

    public List<StructField> getFields() {
        return fields;
    }

    public boolean hasField(String name) {
        return fieldsName.containsKey(name);
    }

    public StructField getField(String name) {
        return fieldsName.get(name);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("struct");
        sb.append("<");
        if (fields.isEmpty()) {
            sb.append("*");
        } else {
            for (StructField structField : fields) {
                sb.append(structField.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

}
