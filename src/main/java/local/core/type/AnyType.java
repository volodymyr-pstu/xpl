package local.core.type;

public class AnyType extends Type {

    public AnyType() {
        super(TypeId.ANYTYPE);
    }

    @Override
    public String toString() {
        return "anytype";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof AnyType)) {
            return false;
        }

        final AnyType type = (AnyType) obj;

        return getTypeId() == type.getTypeId();
    }

    @Override
    public int hashCode() {
        return getTypeId().hashCode();
    }

}
