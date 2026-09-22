package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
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

    @Override
    public Type visit(BaseTypeVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return  "while (" + condition + ")\n\t" + statement;
    }

}
