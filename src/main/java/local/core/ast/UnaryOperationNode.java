package local.core.ast;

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

}
