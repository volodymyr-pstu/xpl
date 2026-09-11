package local.core.ast;

public class AssignmentStatementNode extends StatementNode {

    private final ExpressionNode expression;

    public AssignmentStatementNode(ExpressionNode expression) {
        this.expression = expression;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

}
