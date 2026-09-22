package local.core.type;

public class AnyType extends Type {

    public AnyType() {
        super(TypeId.ANYTYPE);
    }

    @Override
    public String toString() {
        return "anytype";
    }

}
