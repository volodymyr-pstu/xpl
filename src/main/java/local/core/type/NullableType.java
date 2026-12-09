package local.core.type;

import java.util.Objects;

public class NullableType extends Type {

    private final Type nullableType;

    public NullableType(Type nullableType) {
        super(TypeId.NULLABLE);
        this.nullableType = nullableType;
    }

    public Type getNullableType() {
        return nullableType;
    }

    @Override
    public String toString() {
        return nullableType == null ? "nullable" : "nullable<" + nullableType + ">";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof NullableType)) {
            return false;
        }

        final NullableType type = (NullableType) obj;

        return ((getTypeId() == type.getTypeId()) && (nullableType.equals(type.nullableType)));
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTypeId(), nullableType);
    }

}
