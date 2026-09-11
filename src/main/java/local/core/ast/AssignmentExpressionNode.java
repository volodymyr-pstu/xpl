package local.core.ast;

public class AssignmentExpressionNode extends ExpressionNode {

    private final  ExpressionNode leftExpression;
    private final  ExpressionNode rightExpression;

    public AssignmentExpressionNode(ExpressionNode leftExpression, ExpressionNode rightExpression) {
        this.leftExpression = leftExpression;
        this.rightExpression = rightExpression;
    }

    public ExpressionNode getLeftExpression() {
        return leftExpression;
    }

    public ExpressionNode getRightExpression() {
        return rightExpression;
    }

}
