package local.core.ast;

import local.core.type.Type;

public class FunctionArgument {

    private final IdentifierNode name;
    private final Type type;

    public FunctionArgument(IdentifierNode name, Type type) {
        this.name = name;
        this.type = type;
    }

    public IdentifierNode getName() {
        return name;
    }

    public Type getType() {
        return type;
    }

    @Override
    public String toString() {
        return name + ":" + type;
    }

}
