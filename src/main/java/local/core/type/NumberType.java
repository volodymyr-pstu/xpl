package local.core.type;

public class NumberType extends Type {

    public NumberType() {
        super(TypeId.NUMBER);
    }

    @Override
    public String toString() {
        return "number";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof NumberType)) {
            return false;
        }

        final NumberType type = (NumberType) obj;

        return (getTypeId() == type.getTypeId());
    }

    @Override
    public int hashCode() {
        return getTypeId().hashCode();
    }

}
