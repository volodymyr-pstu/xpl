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
            for (int i = 0; i < fields.size(); i++) {
                StructField structField = fields.get(i);
                sb.append(structField.toString());
                if (i < fields.size() - 1) {
                    sb.append(", ");
                }
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof StructType)) {
            return false;
        }

        final StructType type = (StructType) obj;

        return ((getTypeId() == type.getTypeId()) && (fields.equals(type.fields)));
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTypeId(), fields);
    }

}
