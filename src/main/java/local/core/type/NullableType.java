package local.core.type;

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
        return "nullable<" + nullableType + ">";
    }

}
