package local.core.type;

public class VoidType extends Type {

    public VoidType() {
        super(TypeId.VOID);
    }

    @Override
    public String toString() {
        return "void";
    }

}
