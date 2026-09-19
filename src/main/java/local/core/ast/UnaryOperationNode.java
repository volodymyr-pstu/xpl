package local.core.ast;

import local.core.visitors.BaseVisitor;

public class UnaryOperationNode extends ExpressionNode {

    private final UnaryOperator operator;
    private final ExpressionNode expression;

    public UnaryOperationNode(UnaryOperator operator, ExpressionNode expression) {
        this.operator = operator;
        this.expression = expression;
    }

    public UnaryOperator getOperator() {
        return operator;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
