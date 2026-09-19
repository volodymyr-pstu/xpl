package local.core.ast;

import local.core.visitors.BaseVisitor;

public class ReturnNode extends StatementNode {

    private final ExpressionNode expression;

    public  ReturnNode(ExpressionNode expression) {
        this.expression = expression;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
