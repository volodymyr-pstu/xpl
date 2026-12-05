package local.core.type;

import java.util.Objects;

public class StructField {

    private final String name;
    private final Type type;

    public StructField(String name, Type type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public Type getType() {
        return type;
    }

    @Override
    public String toString() {
        return name + ": " + type;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof StructField)) {
            return false;
        }

        final StructField structField = (StructField) obj;

        return ((name.equals(structField.name)) && (type.equals(structField.type)));
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }

}
