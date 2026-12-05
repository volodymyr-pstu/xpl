package local.core.type;

public class BooleanType extends Type {

    public BooleanType() {
        super(TypeId.BOOLEAN);
    }

    @Override
    public String toString() {
        return "boolean";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof BooleanType)) {
            return false;
        }

        final BooleanType type = (BooleanType) obj;

        return getTypeId() == type.getTypeId();
    }

    @Override
    public int hashCode() {
        return getTypeId().hashCode();
    }

}
