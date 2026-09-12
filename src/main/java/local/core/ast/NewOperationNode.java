package local.core.ast;

import local.core.type.Type;

public class NewOperationNode extends ExpressionNode {

    private final Type type;

    public NewOperationNode(Type type) {
        this.type = type;
    }

    public Type getType() {
        return type;
    }

}
