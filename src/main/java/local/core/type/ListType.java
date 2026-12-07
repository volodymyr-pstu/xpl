package local.core.type;

import java.util.Objects;

public class ListType extends Type {

    private final Type listType;

    public ListType(Type listType) {
        super(TypeId.LIST);
        this.listType = listType;
    }

    public Type getListType() {
        return listType;
    }

    @Override
    public String toString() {
        return "list<" + listType + ">";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof ListType)) {
            return false;
        }

        final ListType type = (ListType) obj;

        return ((getTypeId() == type.getTypeId()) && (listType.equals(type.listType)));
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTypeId(), listType);
    }

}
