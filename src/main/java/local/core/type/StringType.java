package local.core.type;

public class StringType extends Type {

    public StringType() {
        super(TypeId.STRING);
    }

    @Override
    public String toString() {
        return "string";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof StringType)) {
            return false;
        }

        final StringType type = (StringType) obj;

        return (getTypeId() == type.getTypeId());
    }

    @Override
    public int hashCode() {
        return getTypeId().hashCode();
    }

}
