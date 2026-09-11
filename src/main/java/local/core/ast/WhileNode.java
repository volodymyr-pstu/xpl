package local.core.ast;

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

}
