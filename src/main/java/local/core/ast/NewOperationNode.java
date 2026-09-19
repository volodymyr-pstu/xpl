package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseVisitor;

public class NewOperationNode extends ExpressionNode {

    private final Type type;

    public NewOperationNode(Type type) {
        this.type = type;
    }

    public Type getType() {
        return type;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
