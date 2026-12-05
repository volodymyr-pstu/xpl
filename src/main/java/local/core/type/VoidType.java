package local.core.type;

public class VoidType extends Type {

    public VoidType() {
        super(TypeId.VOID);
    }

    @Override
    public String toString() {
        return "void";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof VoidType)) {
            return false;
        }

        final VoidType type = (VoidType) obj;

        return getTypeId() == type.getTypeId();
    }

    @Override
    public int hashCode() {
        return getTypeId().hashCode();
    }

}
