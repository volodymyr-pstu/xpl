package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public class IfNode extends StatementNode {

    private final ExpressionNode condition;
    private final StatementNode thenStatement;
    private final StatementNode elseStatement;

    public IfNode(ExpressionNode condition, StatementNode thenStatement, StatementNode elseStatement) {
        this.condition = condition;
        this.thenStatement = thenStatement;
        this.elseStatement = elseStatement;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public StatementNode getThenStatement() {
        return thenStatement;
    }

    public StatementNode getElseStatement() {
        return elseStatement;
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
        return "if (" + condition + ")\n" + thenStatement + (elseStatement != null ? "\n" + elseStatement : "");
    }

    public static class Builder {

        private ExpressionNode condition;
        private StatementNode thenStatement;
        private StatementNode elseStatement;

        public Builder setCondition(ExpressionNode condition) {
            this.condition = condition;
            return this;
        }

        public Builder setThenStatement(StatementNode thenStatement) {
            this.thenStatement = thenStatement;
            return this;
        }

        public Builder setElseStatement(StatementNode elseStatement) {
            this.elseStatement = elseStatement;
            return this;
        }

        public IfNode build() {
            return new IfNode(condition, thenStatement, elseStatement);
        }

    }

}
