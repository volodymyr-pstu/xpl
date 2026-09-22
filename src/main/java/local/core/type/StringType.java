package local.core.type;

public class StringType extends Type {

    public StringType() {
        super(TypeId.STRING);
    }

    @Override
    public String toString() {
        return "string";
    }

}
