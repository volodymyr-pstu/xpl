package local.core.ast;

public class TernaryNode extends ExpressionNode {

    private final ExpressionNode condition;
    private final ExpressionNode thenExpression;
    private final ExpressionNode elseExpression;

    public TernaryNode(ExpressionNode condition, ExpressionNode thenExpression, ExpressionNode elseExpression) {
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

}
