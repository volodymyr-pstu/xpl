package local.core.ast;

import local.core.visitors.BaseVisitor;

public class NothingLiteralNode extends ExpressionNode {

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
