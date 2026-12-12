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

        // nullableType == null means null value. null equals null.
        if ((nullableType == null) && (type.nullableType == null)) {
            return true;
        }

        if ((nullableType != null) && (type.nullableType != null)) {
            // nullable<nullable<T>> is forbidden
            if ((nullableType.getTypeId() == TypeId.NULLABLE) ||
                    (type.nullableType.getTypeId() == TypeId.NULLABLE)) {
                return false;
            }

            return nullableType.equals(type.nullableType);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTypeId(), nullableType);
    }

}
