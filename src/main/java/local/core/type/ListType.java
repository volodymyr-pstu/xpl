package local.core.type;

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

}
