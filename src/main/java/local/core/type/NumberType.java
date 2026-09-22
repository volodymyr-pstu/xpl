package local.core.type;

public class NumberType extends Type {

    public NumberType() {
        super(TypeId.NUMBER);
    }

    @Override
    public String toString() {
        return "number";
    }

}
