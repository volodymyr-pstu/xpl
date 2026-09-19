package local.core.ast;

import local.core.visitors.BaseVisitor;

public class AssignmentStatementNode extends StatementNode {

    private final ExpressionNode expression;

    public AssignmentStatementNode(ExpressionNode expression) {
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
