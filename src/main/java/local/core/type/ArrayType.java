package local.core.type;

public class ArrayType extends Type {

    private final Type arrayType;

    public ArrayType(Type arrayType) {
        super(TypeId.ARRAY);
        this.arrayType = arrayType;
    }

    public Type getArrayType() {
        return arrayType;
    }

    @Override
    public String toString() {
        return "array<" + arrayType + ">";
    }

}
