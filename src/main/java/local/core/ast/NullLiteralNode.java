package local.core.ast;

import local.core.visitors.BaseVisitor;

public class NullLiteralNode extends ExpressionNode {

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
