package local.core.ast;

import local.core.type.Type;
import local.core.visitors.BaseTypeVisitor;
import local.core.visitors.BaseVisitor;
import local.runtime.RuntimeEnvironment;
import local.runtime.values.RTValue;
import local.runtime.visitors.RuntimeVisitor;

public class AssignmentExpressionNode extends ExpressionNode {

    private final ExpressionNode leftExpression;
    private final ExpressionNode rightExpression;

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
        return leftExpression + " = " + rightExpression;
    }

    public static class Builder {

        private ExpressionNode leftExpression;
        private ExpressionNode rightExpression;

        public Builder setLeftExpression(ExpressionNode expression) {
            leftExpression = expression;
            return this;
        }

        public Builder setRightExpression(ExpressionNode expression) {
            rightExpression = expression;
            return this;
        }

        public AssignmentExpressionNode build() {
            return new AssignmentExpressionNode(leftExpression, rightExpression);
        }

    }

}
