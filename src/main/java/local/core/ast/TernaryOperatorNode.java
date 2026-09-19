package local.core.ast;

import local.core.visitors.BaseVisitor;

public class TernaryOperatorNode extends ExpressionNode {

    private final ExpressionNode condition;
    private final ExpressionNode thenExpression;
    private final ExpressionNode elseExpression;

    public TernaryOperatorNode(ExpressionNode condition, ExpressionNode thenExpression, ExpressionNode elseExpression) {
        this.condition = condition;
        this.thenExpression = thenExpression;
        this.elseExpression = elseExpression;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public ExpressionNode getThenExpression() {
        return thenExpression;
    }

    public ExpressionNode getElseExpression() {
        return elseExpression;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
