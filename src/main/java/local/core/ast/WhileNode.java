package local.core.ast;

import local.core.visitors.BaseVisitor;

public class WhileNode extends StatementNode {

    private final ExpressionNode condition;
    private final StatementNode statement;

    public WhileNode(ExpressionNode condition, StatementNode statement) {
        this.condition = condition;
        this.statement = statement;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public StatementNode getStatement() {
        return statement;
    }

    @Override
    public void visit(BaseVisitor visitor) {
        visitor.visit(this);
    }

}
