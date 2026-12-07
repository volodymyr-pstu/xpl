package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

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
    public RTValue visit(RuntimeEnvironment environment, RuntimeVisitor visitor) {
        return visitor.visit(environment, this);
    }

    @Override
    public String toString() {
        return  "while (" + condition + ")\n\t" + statement;
    }

    public static class Builder {

        private ExpressionNode condition;
        private StatementNode statement;

        public Builder setCondition(ExpressionNode condition) {
            this.condition = condition;
            return this;
        }

        public Builder setStatement(StatementNode statement) {
            this.statement = statement;
            return this;
        }

        public WhileNode build() {
            return new WhileNode(condition, statement);
        }

    }

}
