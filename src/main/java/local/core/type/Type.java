package local.core.type;

public abstract class Type {

    private final TypeId typeId;

    public Type(TypeId typeId) {
        this.typeId = typeId;
    }

    public TypeId getTypeId() {
        return typeId;
    }

}
