package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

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
        return expression + ";";
    }

    public static class Builder {

        private ExpressionNode expression;

        public Builder setExpression(ExpressionNode expression) {
            this.expression = expression;
            return this;
        }

        public AssignmentStatementNode build() {
            return new AssignmentStatementNode(expression);
        }

    }

}
