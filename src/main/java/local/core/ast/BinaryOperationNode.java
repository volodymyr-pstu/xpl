package local.core.ast;

import local.core.visitors.BaseVisitor;

public class BinaryOperationNode extends ExpressionNode {

    private final BinaryOperator operator;
    private final ExpressionNode leftExpression;
    private final ExpressionNode rightExpression;

    public BinaryOperationNode(BinaryOperator operator, ExpressionNode leftExpression, ExpressionNode rightExpression) {
        this.operator = operator;
        this.leftExpression = leftExpression;
        this.rightExpression = rightExpression;
    }

    public BinaryOperator getOperator() {
        return operator;
    }

    public ExpressionNode getLeftExpression() {
        return leftExpression;
    }

    public ExpressionNode getRightExpression() {
        return rightExpression;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
